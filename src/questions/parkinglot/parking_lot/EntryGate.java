package questions.parkinglot.parking_lot;

import questions.parkinglot.Entities.Vehicle;
import questions.parkinglot.Ticket;

public class EntryGate {
    public Ticket enter(ParkingBuilding parkingBuilding, Vehicle vehicle) {
            return parkingBuilding.allocate(vehicle);
    }
}
