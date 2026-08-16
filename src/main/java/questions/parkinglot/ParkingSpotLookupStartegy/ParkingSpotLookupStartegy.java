package questions.parkinglot.ParkingSpotLookupStartegy;

import questions.parkinglot.Entities.ParkingSpot;

import java.util.List;

public interface ParkingSpotLookupStartegy {
    ParkingSpot selectSpot(List<ParkingSpot> spotList);
}
