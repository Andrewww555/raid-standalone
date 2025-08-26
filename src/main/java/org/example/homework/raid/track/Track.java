package org.example.homework.raid.track;

import org.example.homework.raid.checkpoint.Checkpoint;
import org.example.homework.raid.vehicle.Vehicle;

import java.util.Collections;
import java.util.List;

public final class Track {
    private final String name;
    private final List<Checkpoint> checkpoints;
    private final List<Vehicle> vehicles;

    Track(String name, List<Checkpoint> checkpoints, List<Vehicle> vehicles) {
        this.name = name;
        this.checkpoints = List.copyOf(checkpoints);
        this.vehicles = List.copyOf(vehicles);
    }

    public String getName() { return name; }
    public List<Checkpoint> getCheckpoints() { return Collections.unmodifiableList(checkpoints); }
    public List<Vehicle> getVehicles() { return Collections.unmodifiableList(vehicles); }
}


