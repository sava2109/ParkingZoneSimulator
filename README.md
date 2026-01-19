# ParkingZoneSimulator

A Java-based simulation of a parking zone management system, featuring automated ticket machines and a dynamic tariff structure.

## Overview

This project simulates a parking zone environment where vehicles arrive at stochastic intervals. Upon arrival, vehicles select a random ticket machine and process payment according to the assigned tariff zone.

## Project Structure

```
src/parking/
  - Tarifirano.java        -> Interface for tariff-able objects
  - TarifiranoVozilo.java  -> Represents a vehicle within a tariff zone
  - Tarifnik.java          -> Manages pricing across different zones
  - ParkingException.java  -> Custom exception handling
  - ParkingAutomat.java    -> Payment machine implementation
  - AktivnaParkingZona.java -> Core simulation logic for the parking zone
  - Main.java              -> Application entry point
```

## Running with Eclipse

1. Launch Eclipse IDE.
2. Navigate to **File -> Import -> General -> Existing Projects into Workspace**.
3. Select the project's root directory.
4. Click **Finish**.
5. Right-click on `Main.java` and select **Run As -> Java Application**.

## Key Features

- **Zone-based Tariff System**: Configurable pricing for different zones.
- **Automated Ticket Machines**: Auto-generated IDs for unique machine identification.
- **Prototype Pattern**: Efficient cloning of parking machine instances.
- **Real-time Simulation**: Stochastic modeling of vehicle arrivals.
- **Concurrency**: Thread-safe implementation for robust simulation.
- **Lifecycle Management**: Tracking zone states (New, Active, Inactive, Destroyed).

## Configuration

Configuration parameters in `Main.java`:

```java
IME_ZONE = "Zona A"     // Zone Name
BR_AUTOMATA = 3         // Number of Machines
TSR = 500               // Mean Inter-Arrival Time (ms)
TARIFE = {120, 90, 60}  // Tariff Rates per Zone
FAZA1 = 5000            // Phase 1 Duration (ms)
FAZA2 = 5000            // Phase 2 Duration (ms)
```

---

# ParkingZoneSimulator (Serbian)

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
