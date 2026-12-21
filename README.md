<div align="center">

# atak-eu

**ATAK euskaraz: ATAK-CIVen interfazea itzultzen duen plugina.<br>
Deskribapenak, ezarpenak, abisuak eta elkarrizketa-koadroak euskaraz. Bloodhound, Geofence eta gainerakoek izen bera dute.**

Euskara · [🇬🇧 English](README.en.md)

![Lizentzia: GPL-3.0](https://img.shields.io/badge/lizentzia-GPL--3.0--or--later-blue?style=for-the-badge)
![Egoera: ATAKen probatzeko](https://img.shields.io/badge/egoera-probatzeko-orange?style=for-the-badge)

![ATAK-CIV 4.6](https://img.shields.io/badge/ATAK--CIV-4.6-6b7d2b?style=flat-square)
![Itzulitako testuak](https://img.shields.io/badge/testuak-3878-555?style=flat-square)
![Gradle gabe](https://img.shields.io/badge/konpilatu-Gradle_gabe-555?style=flat-square)

[Pantaila-argazkiak](docs/CAPTURAS.md) · [Glosarioa](GLOSARIO.md) · [Nola dabilen](#nola-dabilen) · [Konpilatu](#konpilatu) · [Mugak](#mugak)

<img src="docs/img/capturas/ajustes-bloodhound.png" width="100%" alt="ATAK-CIVeko Bloodhound ezarpenak euskaraz, atak-eu pluginarekin">

<img src="docs/img/capturas/menu-herramientas.jpg" width="100%" alt="ATAK-CIVen tresnen menua euskaraz">

</div>

## Ideia

ATAK-CIVek ez dakar euskararik: Android euskaraz izanda ere, ingelesez ikusten da. **atak-eu**-k eskuz egindako
itzulpen bat gehitzen du:

- **3878 testu eta 39 aukera-zerrenda** itzulita: ezarpenak, deskribapenak, abisuak, elkarrizketa-koadroak eta menuak.
- **Tresnen izenak ez dira itzultzen**: Bloodhound, Geofence, GeoChat, Data Package, Point Dropper,
  Range & Bearing, Red X, Quick Pic, Lasso, 9-Line, CASEVAC… Izen orokorrak bai: *Contacts → Kontaktuak*,
  *Routes → Ibilbideak*, *Settings → Ezarpenak*. Irizpideak [glosarioan](GLOSARIO.md) daude.
- **Android euskaraz, ingelesez edo gaztelaniaz dagoela dabil.** Pluginak jatorrizko testua eta ATAKek dakarren
  itzulpen automatikoa ezagutzen ditu, eta bi kasuetan berea jartzen du.
- **Ez du ATAK aldatzen.** Plugin arrunta da; *Ezarpenak → Pluginak* ataletik kargatu edo deskargatzen da.

[atak-es](https://github.com/antonigaudi/atak-es) proiektuaren euskarazko bertsioa da, eta kode bera erabiltzen du.
**Ez instalatu biak batera**: bakoitza bere hizkuntza jartzen saiatuko litzateke.

## Nola dabilen

ATAKen plugin batek ezin ditu aplikazioaren baliabideak ordezkatu, beraz pluginak pantailan ikusten dena itzultzen du:

1. Kargatzean, `assets/eu.json` irakurtzen du (itzulpena baliabide-izenaren arabera) eta ATAKi galdetzen dio zer
   testu duen baliabide bakoitzak ingelesez eta gailuaren hizkuntzan. Horrekin *testu ikusgaia → euskara* hiztegi
   bat egiten du.
2. Hutsuneak dituzten testuak (`Delete %s?`, `Downloading %1$s from %2$s`) eredu bihurtzen dira, fitxategi-izenak,
   dei-izenak edo zenbakiak dituzten mezuak ere itzultzeko.
3. ATAKen leiho guztiak (nagusia, ezarpenak, elkarrizketa-koadroak eta menu gainerakorrak) arakatzen ditu eta
   itzulpena duen testu bakoitza aldatzen du **marraztu baino lehentxeago**. Erabiltzaileak idazten duena ez da ukitzen.

Kodea hemen dago: [`plugin/src/main/java/eus/atakeu/plugin/`](plugin/src/main/java/eus/atakeu/plugin/).

## Instalatu

Hirugarrenen pluginak onartzen dituen ATAK bertsio bat behar da:

- **ATAK-CIV garapen-bertsioa** (ATAK-CIV 4.6 SDKarekin datorren `atak.apk`): plugina dagoen bezala onartzen du.
- **Google Playko ATAK-CIV**: TAK Product Centerrek sinatutako pluginak bakarrik kargatzen ditu; beraz, plugina
  haien sinadura-prozesutik pasatu beharko litzateke ([tak.gov](https://tak.gov/)).

1. Instalatu `build/atak-eu.apk` telefonoan (fitxategi-kudeatzailetik irekita edo `adb install build/atak-eu.apk` erabiliz).
2. Ireki ATAK eta sakatu **☰** → **Plugins**. Zerrenda hutsik badago, sakatu freskatzeko botoia eta gero **OK**.
3. Markatu **ATAK euskaraz** laukia eta sakatu **Load**.

## Konpilatu

Gradle gabe konpilatzen da, Android SDKaren tresnekin. Behar dena:

- Android SDK, `build-tools` eta plataforma batekin (`ANDROID_HOME`, lehenespenez `~/Android/Sdk`).
- JDK 11 edo berriagoa (`JAVA_HOME`).
- ATAK-CIV 4.6 SDKaren `main.jar`, `sdk/main.jar` gisa kopiatuta (edo `ATAK_MAIN_JAR` bidez adierazita).

```bash
./compilar.sh              # build/atak-eu.apk sortzen du
herramientas/probar.sh     # itzulpena egiaztatu eta hiztegia probatzen du
```

## Itzulpena hobetu

Dena [`traduccion/eu.json`](traduccion/eu.json) fitxategian dago. Testu bakoitzak jatorrizkoa (`en`), atak-es-en
gaztelaniazko itzulpen berrikusia (`es`, erreferentzia gisa soilik) eta euskarazkoa (`eu`) ditu. Aldatu `eu`,
exekutatu `herramientas/probar.sh` eta konpilatu berriro. Egiaztapenek huts egiten dute itzulpen batek jatorrizkoaren
hutsune berdinak (`%s`, `%1$d`…) ez baditu edo ingelesezko testu bera bi modutara itzultzen bada.

## Mugak

- **Oraindik ez da ATAKen probatu.** Kodea atak-es-ena da, eta hura probatuta dago, baina baliteke euskarazko
  itzulpenean testu batzuk ez sartzea edo testuinguruan gaizki irakurtzea.
- **Mezu gainerakorrak (toast-ak)** Androidek marrazten ditu 11. bertsiotik aurrera, ATAKetik kanpo, eta ez dira itzultzen.
- **Maparen barruan marrazten dena** ez da itzultzen.
- **ATAK-CIV 4.6.0.5** bertsiorako bakarrik. Beste bertsio batzuekin, testu berriak ingelesez geratzen dira.

## Kredituak eta lizentzia

[ATAK-CIV](https://tak.gov/), TAK Product Centerrena, GPL-3.0 lizentziapean argitaratua. Proiektu hau ez dago
harekin lotuta, ez du haren babesik. Lizentzia: [GPL-3.0-or-later](LICENSE).
