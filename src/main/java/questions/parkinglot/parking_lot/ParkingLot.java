package questions.parkinglot.parking_lot;

import questions.parkinglot.Entities.Vehicle;
import questions.parkinglot.Ticket;
import questions.parkinglot.payment.Payment;

//entry exit parking building
public class ParkingLot {

    private final ParkingBuilding parkingBuilding;
    private final EntryGate entryGate;
    private final ExitGate exitGate;

    public ParkingLot(final ParkingBuilding parkingBuilding,
                      final EntryGate entryGate,
                      final ExitGate exitGate) {
        this.entryGate = entryGate;
        this.exitGate = exitGate;
        this.parkingBuilding = parkingBuilding;
    }

    public Ticket vehicleArrives(Vehicle vehicle) {
        return entryGate.enter(parkingBuilding, vehicle);
    }

    public void vehiclExit(Ticket ticket, Payment payment) {
        exitGate.exit(parkingBuilding, ticket, payment);
    }

}
