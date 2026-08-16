package questions.parkinglot.Entities;

public class ParkingSpot {
    private final String spotId;
    private boolean isEmpty = true;

    public ParkingSpot(final String spotId) {
        this.spotId = spotId;
    }

    public String getSpotId() {
        return spotId;
    }

    public boolean isSpotFree() {
        return isEmpty;
    }

    public void bookSpot(){
        isEmpty = false;
    }

    public void freeSpot() {
        isEmpty = true;
    }
}
