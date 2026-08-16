package questions.parkinglot.ParkingSpotLookupStartegy;

import questions.parkinglot.Entities.ParkingSpot;

import java.util.List;

public class RandomParkingSpotLookupStartegy implements ParkingSpotLookupStartegy {
    @Override
    public ParkingSpot selectSpot(List<ParkingSpot> spotList) {
        for(ParkingSpot spot : spotList) {
            if(spot.isSpotFree()) {
                return spot;
            }
        }
        return null;
    }
}
