package org.example.homework.raid.facility;

public final class CarFacilitiesFactory implements VehicleFacilitiesFactory {
    @Override
    public Facilities createFacilities() {
        return new Facilities() {
            public String parkingSpot() { return "Car parking spot"; }
            public String repairBay() { return "Car repair bay"; }
        };
    }
}


