/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package car_rental;

/**
 *
 * @author Alzah
 */


import java.util.ArrayList;
public class RentalMenu {
public void rentVehicleMenu(User user, ArrayList<Vehicle> vehicles) {
    Scanner sc = new Scanner(System.in);

    System.out.println("Available Vehicles:");
    for (int i = 0; i < vehicles.size(); i++) {
        if (vehicles.get(i).isAvailable())
            System.out.println(i + " - " + vehicles.get(i));
    }

    System.out.print("Select vehicle index: ");
    int index = sc.nextInt();

    Vehicle v = vehicles.get(index);

    System.out.println("Choose rental type:");
    System.out.println("1 - Daily");
    System.out.println("2 - Hourly");
    System.out.println("3 - Monthly");
    int rentType = sc.nextInt();

    System.out.print("Enter number of units (days/hours/months): ");
    int amount = sc.nextInt();

    Booking b = user.rentVehicle(v, rentType, amount);

    System.out.println("Vehicle successfully rented!");
    b.displayBooking();
}

}