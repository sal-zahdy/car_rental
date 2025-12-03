/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package car_rental;

/**
 *
 * @author Alzah
 */
import java.util.Calendar;
import java.util.Date;
import java.util.UUID;

public class Booking {
    private String bookingId;
    private Date rentDate;
    private Date returnDate;
    private boolean paymentStatus;
    private double paymentAmount;
    private User user;
    private Vehicle vehicle;
    private int rentType;  // 1-daily, 2-hourly, 3-monthly
    private int rentAmount;

    public Booking(String id, User user, Vehicle vehicle, Date rentDate,
                   Date returnDate, double paymentAmount,
                   boolean paymentStatus, int rentType, int rentAmount) {

        this.bookingId = id;
        this.user = user;
        this.vehicle = vehicle;
        this.rentDate = rentDate;
        this.returnDate = returnDate;
        this.paymentAmount = paymentAmount;
        this.paymentStatus = paymentStatus;
        this.rentType = rentType;
        this.rentAmount = rentAmount;
    }

    public void displayBooking() {
        System.out.println("Booking ID: " + bookingId);
        System.out.println("Vehicle: " + vehicle.getModel());
        System.out.println("Rent type: " +
                (rentType == 1 ? "Daily" : rentType == 2 ? "Hourly" : "Monthly"));
        System.out.println("Amount: " + rentAmount);
        System.out.println("Price: " + paymentAmount);
    }
}

