# Localització · Analitza i millora

**Obertura:** divendres, 11 de desembre de 2026, a les 15:20.  
**Venciment:** divendres, 11 de desembre de 2026, a les 18:30.  
Horari de La Salle Girona (Europe/Madrid).

## Objectiu

Executa l’aplicació de localització en **Kotlin i Jetpack Compose**, observa què fa i analitza com funciona. Després proposa i implementa millores justificades. Documenta què has entès, què has canviat i com ho has comprovat.

## 1. Preparació

Accepta l’activitat individual de **Classroom 50** des de l’enllaç de la tasca del Moodle La Salle. Clona el teu repositori individual, obre’l amb Android Studio, sincronitza Gradle i executa la base abans de modificar-la.

Si Android Studio ho demana, instal·la l’SDK 37 des de l’SDK Manager i utilitza el JDK integrat d’Android Studio. A l’emulador, configura una ubicació de prova per poder obtenir una lectura.

## 2. Observa i analitza

Prova la ubicació amb el permís concedit i denegat. Compara què es conserva en girar, en sortir de l’app i en tornar-la a obrir. Identifica les dades del dispositiu, les preferències locals i les dades del servei d’astronautes. Localitza els permisos al manifest i al codi, i explica com s’executa i s’atura la consulta periòdica de xarxa.

L’API externa pot fallar o retornar informació antiga: documenta el que observis.

## 3. Proposa i implementa millores

Implementa **almenys dues millores justificades: una funcional i una d’usabilitat o presentació**.

Pots millorar els missatges d’error i el reintent, mostrar la precisió o la procedència d’una lectura, conservar dades de manera coherent, o fer més clara i accessible la pantalla. Escull canvis que resolguin un problema observat. Mantén Kotlin i Compose i explica qualsevol recurs extern que utilitzis.

No es demanen mapes, seguiment en segon pla ni una arquitectura avançada.

## 4. Documenta i comprova

Completa **INFORME.md** a l’arrel del repositori:

- Funcionament inicial i anàlisi del codi.
- Millores, motiu de cada canvi i fitxers modificats.
- Proves amb resultats reals i evidències.
- Conclusió i limitacions pendents.

Distingeix les millores implementades de les que només proposes. Comprova permisos, absència de lectura, gir, reobertura i xarxa amb/sense connexió, més les millores pròpies. Marca com a no provades les proves pendents. A l’emulador configura una ubicació de prova; a les captures utilitza dades simulades.

Guarda les imatges de l’informe a `docs/imatges/`, enllaça-les amb rutes relatives i comprova que es vegin també al PDF.

## 5. Lliurament

**GitHub:** projecte complet, `INFORME.md` i imatges de l’informe al repositori individual d’aquesta activitat. Fes commits amb canvis significatius i comprova el Push al web.

**Moodle La Salle:**

- `INICIALS_LocalApp.zip`: projecte final complet.
- `INICIALS_LocalApp.pdf`: el mateix contingut que `INFORME.md`, amb les imatges llegibles.

**El codi del ZIP ha de coincidir amb GitHub.**

Exclou del ZIP `.git`, `.gradle`, `.idea`, `build`, `app/build` i `local.properties`. Conserva `gradle/`, `gradlew` i `gradlew.bat` perquè el projecte es pugui obrir i compilar.

## Fitxers per orientar-te

| Fitxer | Contingut |
| --- | --- |
| `app/src/main/java/com/example/localitzacio/MainActivity.kt` | Interfície Compose, permisos, localització i consulta de xarxa. |
| `app/src/main/AndroidManifest.xml` | Permisos i declaració de l’activitat. |
| `app/src/main/res/xml/network_security_config.xml` | Configuració d’accés al servei HTTP de l’exemple. |
| `INFORME.md` | Plantilla per documentar l’anàlisi, les millores i les proves. |

## Recursos

- [Permisos de localització](https://developer.android.com/develop/sensors-and-location/location/permissions/runtime).
- [Corrutines i cicle de vida](https://developer.android.com/topic/libraries/architecture/coroutines).
- [API d’astronautes de l’exemple](http://open-notify.org/Open-Notify-API/People-In-Space/).

Base docent adaptada a Kotlin i Compose a partir de [LocalitzacioTrue](https://github.com/ErnestForts/LocalitzacioTrue). El repositori individual de Classroom 50 és el de lliurament.
