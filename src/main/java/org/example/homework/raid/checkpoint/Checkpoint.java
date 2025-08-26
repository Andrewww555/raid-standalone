package org.example.homework.raid.checkpoint;

import org.example.homework.raid.Coordinates;

public abstract class Checkpoint {
    private final String name;
    private final Coordinates coordinates;

    protected Checkpoint(String name, Coordinates coordinates) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("name blank");
        if (coordinates == null) throw new IllegalArgumentException("coordinates null");
        this.name = name;
        this.coordinates = coordinates;
    }

    public String getName() { return name; }
    public Coordinates getCoordinates() { return coordinates; }
}


