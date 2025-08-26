package org.example.homework.raid.checkpoint;

import org.example.homework.raid.Coordinates;

public final class CheckpointFactory {
    public Checkpoint createMandatory(String name, double lat, double lon) {
        return new MandatoryCheckpoint(name, new Coordinates(lat, lon));
    }
    public Checkpoint createOptional(String name, double lat, double lon, double penaltyHours) {
        return new OptionalCheckpoint(name, new Coordinates(lat, lon), penaltyHours);
    }
}


