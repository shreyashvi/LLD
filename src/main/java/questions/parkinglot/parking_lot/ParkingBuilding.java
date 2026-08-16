package questions.parkinglot.parking_lot;

import questions.parkinglot.Entities.ParkingSpot;
import questions.parkinglot.Entities.Vehicle;
import questions.parkinglot.Ticket;
import questions.parkinglot.pricing.CostComputation;

import java.util.List;

//parkimg level
public class ParkingBuilding {

    private final List<ParkingLevel> parkingLevelList;

    public ParkingBuilding(final List<ParkingLevel> parkingLevelList,
                           final CostComputation costComputation) {
        this.parkingLevelList = parkingLevelList;
    }

    public Ticket allocate(Vehicle vehicle) {
        for(ParkingLevel level : parkingLevelList) {
            if(level.isAvailable(vehicle.getVehicleType())) {
                ParkingSpot spot = level.park(vehicle.getVehicleType());
                if(spot != null) {
                    Ticket ticket = new Ticket(vehicle, level, spot);
                    System.out.println("Parking done at level" + level.getLevelNo() + "spot" + spot.getSpotId() );
                    return ticket;
                }
            }
        }
        throw new RuntimeException("Parking is full");
    }

    void release(final Ticket ticket) {
        ticket.getParkingLevel().unPark(ticket.getVehicle().getVehicleType(), ticket.getParkingSpot());
    }
}
