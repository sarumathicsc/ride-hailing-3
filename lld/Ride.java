package lld;

import java.io.Serializable;

public class Ride implements Serializable, Comparable<Ride> {

    private int rideId;
    private String driverName;
    private String vehicleNumber;
    private String pickupLocation;

    public Ride() {}

    public Ride(int rideId, String driverName, String vehicleNumber, String pickupLocation) {
        this.rideId = rideId;
        this.driverName = driverName;
        this.vehicleNumber = vehicleNumber;
        this.pickupLocation = pickupLocation;
    }

    @Override
    public int compareTo(Ride r) {
        return this.rideId - r.rideId;
    }

    @Override
    public String toString() {
        return "Ride [rideId=" + rideId +
               ", driverName=" + driverName +
               ", vehicleNumber=" + vehicleNumber +
               ", pickupLocation=" + pickupLocation + "]";
    }

    public int getRideId() { return rideId; }
    public void setRideId(int rideId) { this.rideId = rideId; }

    public String getDriverName() { return driverName; }
    public void setDriverName(String driverName) { this.driverName = driverName; }

    public String getVehicleNumber() { return vehicleNumber; }
    public void setVehicleNumber(String vehicleNumber) { this.vehicleNumber = vehicleNumber; }

    public String getPickupLocation() { return pickupLocation; }
    public void setPickupLocation(String pickupLocation) { this.pickupLocation = pickupLocation; }
}
