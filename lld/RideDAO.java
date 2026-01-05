package lld;

import java.util.List;

public interface RideDAO {

    void createRide(Ride ride);
    List<Ride> viewAllRides();
    void updateRide(Ride ride);
    void deleteRide(int rideId);
}
