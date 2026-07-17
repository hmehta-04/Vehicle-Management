package com.example.project3.project2;

/**
 * Trip class represents a trip taken based on a booking
 * Monitors vehicle mileage after used
 * @author Vaishvi Patel, Himani Mehta
 */
public class Trip {
    private Booking booking;
    private int beginMileage;
    private int endMileage;
    private boolean surcharge;

    /**
     * Constructor for Trip with the booking done and vehicle mileage before/after trip is taken
     * @param booking done prior to trip being taken
     * @param beginMileage mileage at beginning of trip
     * @param endMileage mileage at end of trip
     */
    public Trip(Booking booking, int beginMileage, int endMileage) {
        this.booking = booking;
        this.beginMileage = beginMileage;
        this.endMileage = endMileage;
        this.surcharge = booking.getVehicle().getCampus() != booking.getDropoff();
    }

    /**
     * Getter for booking in the Trip
     * @return booking details
     */
    public Booking getBooking() {
        return booking;
    }

    /**
     * Getter for starting mileage of Trip
     * @return beginning mileage
     */
    public int getBeginMileage() {
        return beginMileage;
    }

    /**
     * Getter for ending mileage of Trip
     * @return ending mileage
     */
    public int getEndMileage() {
        return endMileage;
    }

    /**
     * Returns whether or not surcharge is applied to Vehicle
     * @return true if the surcharge is necessary, false otherwise
     */
    public boolean isSurcharge() {
        return surcharge;
    }

    /**
     * Gives String format of Trip object
     * @return String representation of Trip
     */
    @Override
    public String toString() {
        if (surcharge) {
            return booking.getVehicle().getPlate() + " " + booking.getBegin() + " ~ "  + booking.getEnd() + " mileage(old): " + beginMileage +
                    " mileage(new): " + endMileage + " mileage(used): " + (endMileage - beginMileage) + " [dropped off: " + booking.getDropoff() +
                    "**]";
        }
        return booking.getVehicle().getPlate() + " " + booking.getBegin() + " ~ "  + booking.getEnd() + " mileage(old): " + beginMileage +
                " mileage(new): " + endMileage + " mileage(used): " + (endMileage - beginMileage) + " [dropped off: " + booking.getDropoff() +
                "]";
    }

    /**
     * Override of equals(), checks if two trips are equal based on bookings
     * @param o the reference object with which to compare
     * @return true if Trip objects are equal, false if not
     */
    @Override
    public boolean equals(Object o) {
        //check if object is the same
        if (this == o) {
            return true;
        }

        if(o == null || getClass() != o.getClass()) {
            return false;
        }
        Trip trip = (Trip) o;

        //compare booking details
        return booking != null && booking.equals(trip.booking);
    }

}