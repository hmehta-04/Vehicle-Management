package com.example.project3.project2;
import com.example.project3.util.*;

/**
 * Booking class represents a vehicle reservation made by employees in the RU system
 * @author Vaishvi Patel, Himani Mehta
 */

public class Booking {
    private Date begin;
    private Date end;
    private Employee employee;
    private Vehicle vehicle;
    private Campus dropoff;

    /**
     * Constructs a booking with start and end dates, employee name, and vehicle
     * @param begin start date of booking
     * @param end end date of booking
     * @param employee employee authorizing reservation
     * @param vehicle vehicle being booked
     * @param dropoff vehicle being dropped off
     */
    public Booking(Date begin, Date end, Employee employee, Vehicle vehicle, Campus dropoff) {
        this.begin = begin;
        this.end = end;
        this.employee = employee;
        this.vehicle = vehicle;
        this.dropoff = dropoff;
    }

    /**
     * Constructs a copy of the given booking
     * @param booking booking information
     */
    public Booking(Booking booking) {
        this.begin = booking.begin;
        this.end = booking.end;
        this.employee = booking.employee;
        this.vehicle = booking.vehicle;
    }

    // getters

    /**
     * Gets the start date of a booking
     * @return begin start date of booking
     */
    public Date getBegin() {
        return begin;
    }

    /**
     * Gets the end date of a booking
     * @return end date of booking
     */
    public Date getEnd() {
        return end;
    }

    /**Gets the employee name
     *
     * @return employee authorizing booking
     */
    public Employee getEmployee() {
        return employee;
    }

    /**
     * Gets the vehicle
     * @return vehicle vehicle being booked
     */
    public Vehicle getVehicle() {
        return vehicle;
    }

    /**
     * Gives dropoff campus of Vehicle associated with Booking
     * @return dropoff campus
     */
    public Campus getDropoff() {
        return dropoff;
    }

    // setters

    /**
     * Sets the beginning date
     * @param begin date booking will start
     */
    public void setBegin(Date begin) {
        this.begin = begin;
    }

    /**
     * Sets the end date
     * @param end date booking will end
     */
    public void setEnd(Date end) {
        this.end = end;
    }

    /**
     * Sets the employee
     * @param employee employee authorizing booking
     */
    public void setEmployee(Employee employee) {
        this.employee = employee;
    }

    /**
     * Sets the vehicle
     * @param vehicle vehicle being booked
     */
    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    /**
     * Overrides Java toString to appropriately convert the booking information
     * @return formatted booking details along with pick up and drop off
     */
    @Override
    public String toString(){
        return vehicle.getPlate() + ":" + vehicle.getMake() + " [" + getVehicle().getCampus() + ":" + vehicle.getCampus().getCity() + "] " + begin +
                " ~ " + end + " [drop off:" + dropoff.toString() + "] [" + employee + "]";
    }

    /**
     * Overrides Java equals to appropriately check equality
     * @param o   the reference object with which to compare.
     * @return boolean, true if equal, false if not
     */
    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Booking b)){
            return false;
        }
        return begin.equals(b.begin) && end.equals(b.end) && vehicle.equals(b.vehicle);
    }
}
