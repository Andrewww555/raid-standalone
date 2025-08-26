package org.example.homework.raid.checkpoint;

import org.example.homework.raid.Coordinates;

public final class OptionalCheckpoint extends Checkpoint {
    private final double penaltyHours;

    public OptionalCheckpoint(String name, Coordinates coordinates, double penaltyHours) {
        super(name, coordinates);
        if (penaltyHours < 0.0) throw new IllegalArgumentException("penalty < 0");
        this.penaltyHours = penaltyHours;
    }

    public double getPenaltyHours() { return penaltyHours; }
}


