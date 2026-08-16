package questions.parkinglot.parking_lot;

import questions.parkinglot.Entities.ParkingSpot;
import questions.parkinglot.enums.VehicleType;
import questions.parkinglot.spotmanagers.ParkingSpotManager;

import java.util.Map;

//veheicletyep, spot manager, level no
public class ParkingLevel {

    private final int levelNo;
    private final Map<VehicleType, ParkingSpotManager> managers;

    public ParkingLevel(int levelNo, Map<VehicleType, ParkingSpotManager> managers) {
        this.levelNo = levelNo;
        this.managers = managers;
    }

    public boolean isAvailable(VehicleType vehicleType) {
        ParkingSpotManager parkingSpotManager = managers.get(vehicleType);
        return parkingSpotManager != null &&  parkingSpotManager.hasFreeSpot();
    }

    public ParkingSpot park(VehicleType vehicleType){
        ParkingSpotManager manager = managers.get(vehicleType);
        return manager.park();
    }

    public void unPark(VehicleType vehicleType, ParkingSpot spot) {
        ParkingSpotManager manager = managers.get(vehicleType);
        if(manager != null) {
            manager.unPark(spot);
        }
    }

    public int getLevelNo() {
        return levelNo;
    }
}
