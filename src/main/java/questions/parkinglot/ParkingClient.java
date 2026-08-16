package questions.parkinglot;

import questions.parkinglot.Entities.ParkingSpot;
import questions.parkinglot.Entities.Vehicle;
import questions.parkinglot.ParkingSpotLookupStartegy.ParkingSpotLookupStartegy;
import questions.parkinglot.ParkingSpotLookupStartegy.RandomParkingSpotLookupStartegy;
import questions.parkinglot.enums.VehicleType;
import questions.parkinglot.parking_lot.*;
import questions.parkinglot.payment.CashPayment;
import questions.parkinglot.payment.UpiPayment;
import questions.parkinglot.pricing.CostComputation;
import questions.parkinglot.pricing.FixedPrcingSTartegy;
import questions.parkinglot.spotmanagers.FourWheelerParkingSpotManager;
import questions.parkinglot.spotmanagers.ParkingSpotManager;
import questions.parkinglot.spotmanagers.TwoWheelerParkingSpotManager;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

//2 level, 4wheel 2wheel
public class ParkingClient {

    public static void main(String[] args) {

        ParkingSpotLookupStartegy startegy = new RandomParkingSpotLookupStartegy();

        Map<VehicleType, ParkingSpotManager> levelOneMangers = new HashMap<>();
        levelOneMangers.put(VehicleType.TWO_WHEELER, new TwoWheelerParkingSpotManager(List.of(new ParkingSpot("L1-spot1"),
                new ParkingSpot("L1-spot2")), startegy));
        levelOneMangers.put(VehicleType.FOUR_WHEELER, new FourWheelerParkingSpotManager(List.of(new ParkingSpot("L1-spot3"),
                new ParkingSpot("L1-spot4")), startegy));

        ParkingLevel level1 = new ParkingLevel(1, levelOneMangers);

        Map<VehicleType, ParkingSpotManager> levelTwoManegr = new HashMap<>();
        levelTwoManegr.put(VehicleType.TWO_WHEELER, new TwoWheelerParkingSpotManager(List.of(new ParkingSpot("L2-spot1"),
                new ParkingSpot("L2-spot2")), startegy));
        levelTwoManegr.put(VehicleType.FOUR_WHEELER, new FourWheelerParkingSpotManager(List.of(new ParkingSpot("L2-spot3"),
                new ParkingSpot("L2-spot4")), startegy));

        ParkingLevel level2 = new ParkingLevel(2, levelTwoManegr);

        ParkingBuilding parkingBuilding = new ParkingBuilding(List.of(level1, level2), new CostComputation(new FixedPrcingSTartegy()));

        ParkingLot parkingLot = new ParkingLot(parkingBuilding, new EntryGate(), new ExitGate(new CostComputation(new FixedPrcingSTartegy())));

        Vehicle bike1 = new Vehicle("bike01",VehicleType.TWO_WHEELER);
        Vehicle car1 = new Vehicle("car01", VehicleType.FOUR_WHEELER);

        Ticket t1 = parkingLot.vehicleArrives(bike1);
        Ticket t2 = parkingLot.vehicleArrives(car1);

        parkingLot.vehiclExit(t2, new UpiPayment());
        parkingLot.vehiclExit(t1, new CashPayment());



    }
}
