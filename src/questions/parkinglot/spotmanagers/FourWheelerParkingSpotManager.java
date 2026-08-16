package questions.parkinglot.spotmanagers;

import questions.parkinglot.Entities.ParkingSpot;
import questions.parkinglot.ParkingSpotLookupStartegy.ParkingSpotLookupStartegy;

import java.util.List;

public class FourWheelerParkingSpotManager extends ParkingSpotManager{

    public FourWheelerParkingSpotManager(List<ParkingSpot> parkingSpotList, ParkingSpotLookupStartegy lookupStartegy) {
        super(parkingSpotList, lookupStartegy);
    }
}
