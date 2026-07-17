package com.example.project3.project2;

import com.example.project3.util.*;

import static com.example.project3.util.Sort.*;

/**
 * Reservation class manages all vehicle booking records in the system
 * Extends List to provide methods for searching, sorting, and printing reservations
 * @author Vaishvi Patel, Himani Mehta
 */
public class Reservation extends List<Booking> {

    /**
     * Constructs an empty Reservation list
     */
    public Reservation() {
        super();
    }

    /**
     * Searches for a booking record with a given vehicle plate
     * @param plate the plate of the vehicle
     * @return the Booking object matching the plate, otherwise null
     */
    public Booking getByPlate(String plate) {
        for (Booking booking : this) {
            if(booking.getVehicle().getPlate().equals(plate)) {
                return booking;
            }
        }
        return null;
    }

    /**
     * Searches for a booking by both vehicle plate and end date
     * @param plate plate of the vehicle
     * @param date end date of the booking
     * @return the Booking object matching both plate and date, otherwise null
     */
    public Booking getByPlateAndEndDate(String plate, Date date) {
        for (Booking booking : this) {
            if(booking.getEnd().equals(date) &&  booking.getVehicle().getPlate().equals(plate)) {
                return booking;
            }
        }
        return null;
    }

    /**
     * Return the earliest ending date amongst all bookings
     * @return the earliest Date of any booking in the list, null if other bookings do not exist
     */
    public Date getEarliestEndingDate() {
        if (this.size() == 0) {
            return null;
        }
        Date minDate = this.get(0).getEnd();
        for (int i = 1; i < this.size(); i++) {
            if (this.get(i).getEnd().compareTo(minDate) < 0) {
                minDate = this.get(i).getEnd();
            }
        }
        return minDate;
    }

    /**
     * Prints all reservations sorted by city, license plate, and beginning date, otherwise displays a message with empty record list
     */
    public void printReservationByCity() {
        List<Booking> sortedReservation = sortBookingByCity(this);
        if(sortedReservation.isEmpty()){
            System.out.println("There is no booking record.");
        }else{
            System.out.println("*List of reservations ordered by location/license plate/beginning date.");
            for (Booking booking : sortedReservation) {
                System.out.println(booking);
            }
            System.out.println("*end of list.\n");
        }
    }

    /**
     * Prints all reservations sorted by department and employee
     */
    public void printReservationByDept() {
        List<Booking> sortedReservation = sortBookingByDept(this);
        if(sortedReservation.isEmpty()){
            System.out.println("There is no booking record.");
        }else{
            System.out.println("*List of reservations ordered by department and employee.");
            Department currentDept = null;
            for (Booking booking : sortedReservation) {
                if(currentDept != booking.getEmployee().getDepartment()) {
                    currentDept = booking.getEmployee().getDepartment();
                    System.out.println("--" + formatDepartmentName(currentDept) + "--");
                }
                System.out.println("\t" + booking);
            }
            System.out.println("*end of list.\n");
        }
    }

    /**
     * formatDepartmentName() formats Department enum values to String values
     * For use in printByDept()
     * @param dept enum value to format
     * @return a properly formatted department name string
     */
    private String formatDepartmentName(Department dept) {
        return switch (dept) {
            case BUSINESS_ANALYTICS_INFORMATION_TECHNOLOGY -> "Business Analytics and Information Technology";
            case COMPUTER_SCIENCE -> "Computer Science";
            case ELECTRICAL_ENGINEERING -> "Electrical Engineering";
            case INFORMATION_TECHNOLOGY_INFORMATICS -> "Information Technology and Informatics";
            case MATH -> "Mathematics";
            default -> "";
        };
    }
}
