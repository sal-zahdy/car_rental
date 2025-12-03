/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package car_rental;

/**
 *
 * @author Alzah
 */
import java.util.Date;

public class Vehicle implements Comparable<Vehicle> {
    private String model;
    private String company;
    private Date date;
    private Date entryDate;
    private String color;
    private String status;
    private boolean available = true;
    private char vehicleClass;
    private int pricePerDay;
    private int pricePerHour;
    private int pricePerMonth;

    static int numberOfVehicles = 0;
    static int numberOfBookedVehicles = 0;

    public Vehicle(String model, String company, Date date, Date entryDate,
                   String color, String status, char vehicleClass,
                   int pricePerDay, int pricePerHour, int pricePerMonth) {
        this.model = model;
        this.company = company;
        this.date = date;
        this.entryDate = entryDate;
        this.color = color;
        this.status = status;
        this.vehicleClass = vehicleClass;
        this.pricePerDay = pricePerDay;
        this.pricePerHour = pricePerHour;
        this.pricePerMonth = pricePerMonth;

        numberOfVehicles++;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
        if (available) numberOfBookedVehicles--;
        else numberOfBookedVehicles++;
    }

    public int calculatePrice(int type, int amount) {
        // type: 1 = daily, 2 = hourly, 3 = monthly
        switch (type) {
            case 1: return amount * pricePerDay;
            case 2: return amount * pricePerHour;
            case 3: return amount * pricePerMonth;
            default: return 0;
        }
    }

    @Override
    public int compareTo(Vehicle other) {
        return this.model.compareToIgnoreCase(other.model);
    }

    @Override
    public String toString() {
        return "Vehicle{" +
                "model='" + model + '\'' +
                ", company='" + company + '\'' +
                ", available=" + available +
                ", vehicleClass=" + vehicleClass +
                ", priceDay=" + pricePerDay +
                ", priceHour=" + pricePerHour +
                ", priceMonth=" + pricePerMonth +
                '}';
    }
}
