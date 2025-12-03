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
import java.util.Calendar;
import java.util.Date;
import java.util.UUID;

public class User extends Person {
    private int current_rents;
    private int rents;

    public User(String name, String id, String phone_number, String email) {
        super(name, id, phone_number, email);
        current_rents = 0;
        rents = 0;
    }

    public Booking rentVehicle(Vehicle v, int rentType, int amount) {
        if (!v.isAvailable())
            throw new IllegalStateException("Vehicle not available");

        if (current_rents >= 3)
            throw new IllegalStateException("Rent limit reached");

        int price = v.calculatePrice(rentType, amount);

        v.setAvailable(false);
        current_rents++;
        rents++;

        return new Booking("B" + System.currentTimeMillis(), this, v,
                new Date(), null, price, false);
    }

    public void returnVehicle(Vehicle v) {
        v.setAvailable(true);
        current_rents--;
    }
}
