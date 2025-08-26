package org.example.homework.raid.track;

import org.example.homework.raid.checkpoint.Checkpoint;
import org.example.homework.raid.vehicle.Vehicle;

import java.util.ArrayList;
import java.util.List;

public final class TrackBuilder {
    private String name;
    private final List<Checkpoint> checkpoints = new ArrayList<>();
    private final List<Vehicle> vehicles = new ArrayList<>();

    public TrackBuilder name(String name) { this.name = name; return this; }
    public TrackBuilder addCheckpoint(Checkpoint cp) { this.checkpoints.add(cp); return this; }
    public TrackBuilder addVehicle(Vehicle v) { this.vehicles.add(v); return this; }

    public Track build() {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Track name blank");
        return new Track(name, checkpoints, vehicles);
    }
}


