package com.example.localitzacio

import android.Manifest
import android.annotation.SuppressLint
import android.content.pm.PackageManager
import android.location.LocationManager
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.core.location.LocationManagerCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/** Base d'anàlisi. Amplia-la després d'observar i documentar el comportament inicial. */
class MainActivity : ComponentActivity() {
    private var ubicacio by mutableStateOf("Encara no s’ha consultat la ubicació")
    private var ultimaLectura by mutableStateOf("Cap")
    private var astronautes by mutableStateOf("Consultant el servei d’astronautes…")
    private var buscant by mutableStateOf(false)
    private var consultaActual: android.os.CancellationSignal? = null
    private val gestor by lazy { getSystemService(LOCATION_SERVICE) as LocationManager }
    private val preferencies by lazy { getSharedPreferences("localitzacio", MODE_PRIVATE) }

    private val permisos = registerForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) {
        if (tePermis()) consultarUbicacio()
        else ubicacio = "Permís denegat. Pots tornar-ho a provar o revisar els permisos als ajustos."
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Persistim l'hora, però encara no les coordenades: analitza aquesta diferència.
        ultimaLectura = preferencies.getString("ultimaLectura", "Cap") ?: "Cap"
        ubicacio = savedInstanceState?.getString("ubicacio") ?: ubicacio
        setContent {
            MaterialTheme {
                Surface(Modifier.fillMaxSize()) {
                    Column(
                        Modifier.fillMaxSize().safeDrawingPadding()
                            .verticalScroll(rememberScrollState()).padding(24.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Text("Localització", style = MaterialTheme.typography.headlineMedium)
                        Text("Observa, analitza i millora", style = MaterialTheme.typography.titleMedium)
                        Text(ubicacio)
                        Text("Última lectura de localització: $ultimaLectura")
                        Button(onClick = { demanarUbicacio() }, enabled = !buscant) {
                            Text(if (buscant) "Cercant ubicació…" else "Actualitza la ubicació")
                        }
                        HorizontalDivider()
                        Text("Dades de xarxa", style = MaterialTheme.typography.titleLarge)
                        Text(astronautes)
                        Text("Consulta automàtica en entrar i cada 10 minuts mentre la pantalla està activa.")
                        // TODO: personalitza la pantalla amb una decisió visual justificada.
                    }
                }
            }
        }
        // No utilitzem AsyncTask ni bucles que continuïn consultant amb l'app aturada.
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                while (true) {
                    astronautes = consultarAstronautes()
                    delay(10 * 60 * 1000L)
                }
            }
        }
    }

    private fun tePermis(): Boolean = tePermis(Manifest.permission.ACCESS_COARSE_LOCATION) ||
        tePermis(Manifest.permission.ACCESS_FINE_LOCATION)

    private fun tePermis(permis: String) = ContextCompat.checkSelfPermission(this, permis) ==
        PackageManager.PERMISSION_GRANTED

    private fun demanarUbicacio() {
        if (tePermis()) consultarUbicacio()
        else permisos.launch(arrayOf(
            Manifest.permission.ACCESS_COARSE_LOCATION,
            Manifest.permission.ACCESS_FINE_LOCATION
        ))
    }

    @SuppressLint("MissingPermission") // El permís es comprova també just abans de la consulta.
    private fun consultarUbicacio() {
        if (!tePermis()) {
            ubicacio = "Cal autoritzar la localització."
            return
        }
        val precis = tePermis(Manifest.permission.ACCESS_FINE_LOCATION)
        val proveidor = when {
            precis && gestor.isProviderEnabled(LocationManager.GPS_PROVIDER) -> LocationManager.GPS_PROVIDER
            gestor.isProviderEnabled(LocationManager.NETWORK_PROVIDER) -> LocationManager.NETWORK_PROVIDER
            else -> null
        }
        if (proveidor == null) {
            ubicacio = "No hi ha cap proveïdor disponible per al permís concedit. Revisa la localització del dispositiu."
            return
        }
        consultaActual?.cancel()
        val cancelacio = android.os.CancellationSignal()
        consultaActual = cancelacio
        buscant = true
        ubicacio = "Esperant una lectura…"
        try {
            LocationManagerCompat.getCurrentLocation(
                gestor, proveidor, cancelacio, ContextCompat.getMainExecutor(this)
            ) { lectura ->
                if (consultaActual !== cancelacio) return@getCurrentLocation
                consultaActual = null
                buscant = false
                if (lectura == null) {
                    ubicacio = "No s’ha obtingut cap lectura. Torna-ho a provar."
                } else {
                    ubicacio = "Latitud: ${lectura.latitude}\nLongitud: ${lectura.longitude}"
                    ultimaLectura = SimpleDateFormat("dd/MM/yyyy HH:mm:ss", Locale.getDefault()).format(Date())
                    preferencies.edit().putString("ultimaLectura", ultimaLectura).apply()
                }
            }
        } catch (_: SecurityException) {
            buscant = false
            consultaActual = null
            ubicacio = "El permís ha canviat. Torna a autoritzar la localització."
        } catch (_: IllegalArgumentException) {
            buscant = false
            consultaActual = null
            ubicacio = "El proveïdor no està disponible."
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        outState.putString("ubicacio", ubicacio)
        super.onSaveInstanceState(outState)
    }

    override fun onStop() {
        consultaActual?.cancel()
        consultaActual = null
        if (buscant) ubicacio = "Consulta interrompuda en sortir de la pantalla. Torna-ho a provar."
        buscant = false
        super.onStop()
    }
}

/** La consulta de xarxa s'executa fora del fil de la interfície i no rep coordenades. */
private suspend fun consultarAstronautes(): String = withContext(Dispatchers.IO) {
    var connexio: HttpURLConnection? = null
    try {
        // Servei de l'exemple original: HTTP autoritzat només per a aquest domini al manifest.
        connexio = URL("http://api.open-notify.org/astros.json").openConnection() as HttpURLConnection
        connexio.connectTimeout = 5000
        connexio.readTimeout = 5000
        if (connexio.responseCode != HttpURLConnection.HTTP_OK) {
            "El servei ha respost amb un error HTTP (${connexio.responseCode})."
        } else {
            val resposta = connexio.inputStream.bufferedReader().use { it.readText() }
            val json = JSONObject(resposta)
            require(json.optString("message") == "success")
            val nombre = json.getInt("number")
            require(nombre >= 0)
            "Astronautes a l’espai: $nombre"
        }
    } catch (e: CancellationException) {
        throw e
    } catch (_: Exception) {
        // TODO: distingeix manca de connexió, temps d'espera i resposta invàlida.
        "No s’han pogut obtenir les dades d’astronautes."
    } finally {
        connexio?.disconnect()
    }
}
