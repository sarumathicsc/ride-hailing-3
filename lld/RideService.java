package lld;

import java.io.*;
import java.util.*;
import java.util.regex.Pattern;

public class RideService implements RideDAO {

    private File data;
    private List<Ride> rides;

    public RideService() {
        data = new File("rideinfo.doc");
        if (!data.exists()) {
            try {
                data.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    private void writeToFile() {
        try (ObjectOutputStream oos =
             new ObjectOutputStream(new FileOutputStream(data))) {
            oos.writeObject(rides);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void readFromFile() {
        try {
            if (data.length() == 0) {
                rides = new ArrayList<>();
            } else {
                ObjectInputStream ois =
                        new ObjectInputStream(new FileInputStream(data));
                rides = (List<Ride>) ois.readObject();
                ois.close();
            }
        } catch (IOException | ClassNotFoundException e) {
            rides = new ArrayList<>();
        }
    }

    // Regex validation
    private void validateVehicleNumber(String vehicleNumber)
            throws InvalidVehicleNumberException {

        String regex = "^[A-Z]{2}-\\d{2}-[A-Z]{2}-\\d{4}$";
        if (!Pattern.matches(regex, vehicleNumber)) {
            throw new InvalidVehicleNumberException("Invalid Vehicle Number Format");
        }
    }

    @Override
    public void createRide(Ride ride) {
        try {
            validateVehicleNumber(ride.getVehicleNumber());
            readFromFile();
            rides.add(ride);
            writeToFile();
            System.out.println("Ride created successfully");
        } catch (InvalidVehicleNumberException e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public List<Ride> viewAllRides() {
        readFromFile();
        Collections.sort(rides); // Comparable → rideId
        return rides;
    }

    @Override
    public void updateRide(Ride ride) {
        readFromFile();
        for (int i = 0; i < rides.size(); i++) {
            if (rides.get(i).getRideId() == ride.getRideId()) {
                rides.set(i, ride);
                writeToFile();
                System.out.println("Ride updated successfully");
                return;
            }
        }
        System.out.println("Ride not found");
    }

    @Override
    public void deleteRide(int rideId) {
        readFromFile();
        Iterator<Ride> it = rides.iterator();
        while (it.hasNext()) {
            if (it.next().getRideId() == rideId) {
                it.remove();
                writeToFile();
                System.out.println("Ride deleted successfully");
                return;
            }
        }
        System.out.println("Ride not found");
    }

    // Sorting using Comparator
    public List<Ride> sortByDriverName() {
        readFromFile();
        rides.sort(new DriverNameComparator());
        return rides;
    }
}
