package org.example.homework.raid.pool;

import org.example.homework.raid.vehicle.Vehicle;

import java.util.function.Supplier;

public final class VehiclePool {
    private final ObjectPool<Vehicle> pool;
    public VehiclePool(Supplier<Vehicle> supplier) { this.pool = new ObjectPool<>(supplier); }
    public Vehicle acquire() { return pool.acquire(); }
    public void release(Vehicle v) { pool.release(v); }
}


