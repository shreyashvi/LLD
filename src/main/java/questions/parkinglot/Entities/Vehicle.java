package questions.parkinglot.Entities;

import questions.parkinglot.enums.VehicleType;

public class Vehicle {
    private String vehicleno;
    private VehicleType vehicleType;

    public Vehicle(final String vehicleno, final VehicleType vehicleType) {
        this.vehicleno = vehicleno;
        this.vehicleType = vehicleType;
    }

    public String getVehicleno() {
        return vehicleno;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }
}
