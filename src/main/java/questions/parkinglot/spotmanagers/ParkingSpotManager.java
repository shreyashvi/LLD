package questions.parkinglot.spotmanagers;

import questions.parkinglot.Entities.ParkingSpot;
import questions.parkinglot.ParkingSpotLookupStartegy.ParkingSpotLookupStartegy;

import java.util.List;
import java.util.concurrent.locks.ReentrantLock;

//list of parking spot, parking spot lookup strategy
//park
//unpark
//freespot
public abstract class ParkingSpotManager {
    protected final List<ParkingSpot> parkingSpotList;
    protected final ParkingSpotLookupStartegy lookupStartegy;
    private final ReentrantLock lock = new ReentrantLock(true);

    protected ParkingSpotManager(List<ParkingSpot> parkingSpotList,
                                 ParkingSpotLookupStartegy lookupStartegy) {
        this.parkingSpotList = parkingSpotList;
        this.lookupStartegy = lookupStartegy;
    }

    public ParkingSpot park() {
        lock.lock();
        try {
            ParkingSpot spot = lookupStartegy.selectSpot(parkingSpotList);
            if(spot == null){
                return null;
            }
            spot.bookSpot();
            return spot;
        } finally {
            lock.unlock();
        }
    }

    public void unPark(ParkingSpot spot) {
        lock.lock();
        try {
            spot.freeSpot();
        } finally {
            lock.unlock();
        }
    }

    public boolean hasFreeSpot() {
        lock.lock();
        try {
            return parkingSpotList.stream().anyMatch(ParkingSpot::isSpotFree);
        } finally {
            lock.unlock();
        }
    }

}
