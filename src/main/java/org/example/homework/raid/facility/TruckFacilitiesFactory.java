package org.example.homework.raid.facility;

public final class TruckFacilitiesFactory implements VehicleFacilitiesFactory {
    @Override
    public Facilities createFacilities() {
        return new Facilities() {
            public String parkingSpot() { return "Heavy truck parking area"; }
            public String repairBay() { return "Heavy truck parking area"; }
        };
    }
}


