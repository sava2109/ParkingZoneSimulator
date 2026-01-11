# ParkingZoneSimulator

Java projekat za simulaciju parking zone sa automatima i tarifnim sistemom.

## Opis

Ovaj projekat simulira rad parking zone gde vozila dolaze u slucajnim intervalima,
parkiraju se na slucajan automat i placaju parkiranje prema tarifnoj zoni.

## Struktura

```
src/parking/
  - Tarifirano.java        -> Interfejs za tarifne objekte
  - TarifiranoVozilo.java  -> Vozilo sa tarifnom zonom
  - Tarifnik.java          -> Cene po zonama
  - ParkingException.java  -> Izuzetak za greske
  - ParkingAutomat.java    -> Automat za naplatu
  - AktivnaParkingZona.java -> Parking zona sa simulacijom
  - Main.java              -> Glavni program
```

## Pokretanje u Eclipse

1. Otvori Eclipse IDE
2. File -> Import -> General -> Existing Projects into Workspace
3. Izaberi root folder projekta
4. Finish
5. Desni klik na Main.java -> Run As -> Java Application

## Funkcionalnosti

- Tarifnik sa cenama po zonama
- Parking automati sa automatskim ID-ovima
- Kopiranje automata (prototype pattern)
- Simulacija dolazaka vozila u realnom vremenu
- Thread-safe implementacija
- Zivotni ciklus zone (nova/aktivna/neaktivna/unistena)

## Konfiguracija (Main.java)

```java
IME_ZONE = "Zona A"     // naziv zone
BR_AUTOMATA = 3         // broj automata
TSR = 500               // srednje vreme izmedju dolazaka (ms)
TARIFE = {120, 90, 60}  // cene po zonama
FAZA1 = 5000            // trajanje prve faze (ms)
FAZA2 = 5000            // trajanje druge faze (ms)
```

## Autor

Domaci zadatak - Programiranje
