package org.example.homework.raid;

import org.example.homework.raid.checkpoint.Checkpoint;
import org.example.homework.raid.checkpoint.CheckpointFactory;
import org.example.homework.raid.facility.CarFacilitiesFactory;
import org.example.homework.raid.facility.TruckFacilitiesFactory;
import org.example.homework.raid.pool.VehiclePool;
import org.example.homework.raid.track.Track;
import org.example.homework.raid.track.TrackBuilder;
import org.example.homework.raid.vehicle.Car;
import org.example.homework.raid.vehicle.Truck;
import org.example.homework.raid.vehicle.Vehicle;

public class Demo {
    public static void main(String[] args) {
        Settings.getInstance().setDefaultOptionalPenaltyHours(2.0);

        CheckpointFactory cpf = new CheckpointFactory();
        Checkpoint cp1 = cpf.createMandatory("CP-Start", 55.75, 37.62);
        Checkpoint cp2 = cpf.createOptional("CP-Lake", 55.80, 37.70, Settings.getInstance().getDefaultOptionalPenaltyHours());
        Checkpoint cp3 = cpf.createOptional("CP-Forest", 55.85, 37.65, 1.5);

        Vehicle carProto = new Car("A000AA77", "red", 150, 50.0);
        Vehicle truckProto = new Truck("T999TT77", "blue", 300, 120.0);
        Vehicle car1 = carProto.clone();
        Vehicle car2 = carProto.clone();
        Vehicle car3 = carProto.clone();
        Vehicle truck1 = truckProto.clone();

        System.out.println(new CarFacilitiesFactory().createFacilities().parkingSpot());
        System.out.println(new TruckFacilitiesFactory().createFacilities().repairBay());

        Track track = new TrackBuilder()
                .name("Raid-Student-Step2")
                .addCheckpoint(cp1)
                .addCheckpoint(cp2)
                .addCheckpoint(cp3)
                .addVehicle(car1)
                .addVehicle(car2)
                .addVehicle(car3)
                .addVehicle(truck1)
                .build();

        System.out.println("Track: " + track.getName() + ", CPs=" + track.getCheckpoints().size() + ", vehicles=" + track.getVehicles().size());

        VehiclePool vehiclePool = new VehiclePool(carProto::clone);
        Vehicle pooledCar = vehiclePool.acquire();
        System.out.println("Acquired pooled vehicle with plate: " + pooledCar.getPlateNumber());
        vehiclePool.release(pooledCar);
    }
}


