# Informe · Localització: analitza i millora

**Nom i cognoms:**  
**Grup:**  
**Repositori individual:**  
**Data:**  
**Commit final revisat:**  

Substitueix les indicacions per les teves respostes. Aquest document i el PDF final han de tenir el mateix contingut, incloses les imatges necessàries. Guarda les imatges a `docs/imatges/` i enllaça-les amb rutes relatives.

## 1. Què fa l’aplicació inicial?

Explica el comportament observat, sense limitar-te a repetir el codi.

- Què passa en prémer «Actualitza la ubicació»? Quina diferència hi ha entre el permís precís i l’aproximat?
- Quines dades provenen del dispositiu i quines d’un servei de xarxa? La consulta d’astronautes necessita conèixer la teva ubicació?
- Què es desa entre sessions? Què es conserva en girar? Què es perd en tancar i tornar a obrir?
- Quan es consulta l’API i què passa quan l’app surt del primer pla?
- Quin recorregut segueix una acció des del botó fins a l’actualització del text en Compose?

## 2. Anàlisi del codi

Identifica els fitxers i les funcions implicats en la interfície, els permisos, la localització, la persistència i la xarxa. Explica per què la consulta de xarxa no es fa al fil de la interfície i per què el servei HTTP té una configuració específica.

## 3. Millores proposades i implementades

Implementa almenys una millora funcional i una d’usabilitat o presentació.

| Millora | Problema observat | Què proposes i per què | Fitxers o funcions modificats | Resultat i limitacions |
| --- | --- | --- | --- | --- |
| Funcional | | | | |
| Usabilitat o presentació | | | | |

Explica les decisions amb fragments breus del teu codi i evidències abans/després. Distingeix què has implementat de què només proposes. Si has utilitzat ajuda o recursos externs, indica on i explica com has verificat el resultat.

## 4. Proves realitzades

Completa només les proves que hagis fet; escriu «No provada» quan correspongui. Indica el dispositiu o l’emulador i la versió d’Android. Utilitza coordenades simulades per a les captures.

| Prova | Passos realitzats | Resultat esperat | Resultat observat | Evidència o incidència |
| --- | --- | --- | --- | --- |
| Primera execució i permís concedit | | | | |
| Permís denegat | | | | |
| Localització desactivada o lectura no disponible | | | | |
| Girar la pantalla | | | | |
| Tancar i tornar a obrir | | | | |
| Consulta d’astronautes amb connexió | | | | |
| Consulta d’astronautes sense connexió | | | | |
| Millora funcional pròpia | | | | |
| Millora d’usabilitat pròpia | | | | |

## 5. Conclusió i comprovació del lliurament

Què has après? Quina limitació queda pendent? Què milloraries a continuació?

- [ ] El projecte compila i he provat la versió final.
- [ ] He fet Push i he comprovat el codi al repositori individual correcte.
- [ ] El ZIP conté el mateix codi i l’informe que GitHub.
- [ ] El PDF conté la versió final d’aquest informe i les imatges són llegibles.
- [ ] He lliurat el ZIP i el PDF al Moodle.
