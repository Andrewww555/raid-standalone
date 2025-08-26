## Trophy-Raid Patterns Demo (Standalone, no Gradle)

This is a minimal Java project demonstrating six GoF patterns on a simple trophy-raid domain: checkpoints and vehicles on a track. The project is self-contained — just `javac/java` and a batch script.

### How to Run (Windows)
- Option A: double-click `run-demo.bat`
- Option B: from terminal in this folder:
```cmd
run-demo.bat
```
The script compiles sources from `src/main/java` into `out/` and runs `org.example.homework.raid.Demo`.

### What You’ll See
- Output lines from different pattern demos (parking/repair facilities, track info, pooled vehicle acquisition).

### Patterns Map
- Factory Method: `src/main/java/org/example/homework/raid/checkpoint/CheckpointFactory.java`
  - Creates mandatory/optional checkpoints from primitives.
- Abstract Factory: `src/main/java/org/example/homework/raid/facility/CarFacilitiesFactory.java`, `TruckFacilitiesFactory.java`
  - Provides parking/repair facilities per vehicle type.
- Builder: `src/main/java/org/example/homework/raid/track/TrackBuilder.java` → `Track.java`
  - Stepwise track assembly: name → checkpoints → vehicles → build.
- Prototype: `src/main/java/org/example/homework/raid/vehicle/Vehicle.java` (+ `Car`, `Truck`)
  - Clone vehicles from a prototype instead of reconstructing.
- Singleton: `src/main/java/org/example/homework/raid/Settings.java`
  - Global settings (e.g., default penalty hours) with thread-safe lazy initialization.
- Object Pool: `src/main/java/org/example/homework/raid/pool/ObjectPool.java`, `VehiclePool.java`
  - Acquire/release reusable objects (example: vehicles).

### Domain Overview
- Coordinates with range validation: `raid/Coordinates.java`
- Checkpoints: mandatory vs optional with penalty: `raid/checkpoint/*`
- Vehicles: `raid/vehicle/*`
- Track and builder: `raid/track/*`

### Teacher Notes (what to look for)
- Each pattern is isolated and referenced from `Demo.java` for clarity.
- No frameworks, plain Java; easy to read in class or during review.

### License
Educational, no license specified. Use freely for study purposes.


