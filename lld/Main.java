package lld;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        RideService service = new RideService();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println(
                "1.Create Ride\n2.View All Rides\n3.Update Ride\n4.Delete Ride\n5.Sort by Driver Name\nAny other to Exit"
            );
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    Ride r = new Ride();
                    r.setRideId(sc.nextInt());
                    r.setDriverName(sc.next());
                    r.setVehicleNumber(sc.next());
                    r.setPickupLocation(sc.next());
                    service.createRide(r);
                    break;

                case 2:
                    System.out.println(service.viewAllRides());
                    break;

                case 3:
                    Ride ur = new Ride();
                    ur.setRideId(sc.nextInt());
                    ur.setDriverName(sc.next());
                    ur.setVehicleNumber(sc.next());
                    ur.setPickupLocation(sc.next());
                    service.updateRide(ur);
                    break;

                case 4:
                    int id = sc.nextInt();
                    service.deleteRide(id);
                    break;

                case 5:
                    System.out.println(service.sortByDriverName());
                    break;

                default:
                    System.out.println("Exiting...");
                    sc.close();
                    return;
            }
        } while (true);
    }
}
