package com.example.project3.project2;
import com.example.project3.util.*;

/**
 * Vehicle class serves as an abstract base class for a general vehicle in the fleet system
 * Identifies plates, makes, models, mileage, and locations
 * @author Vaishvi Patel, Himani Mehta
 */
public abstract class Vehicle implements Comparable<Vehicle> {
    protected Campus campus; //campus location
    protected String plate; //license plate number
    protected Date obtained; //Date class described in the next page
    protected Make make; //Make is an enum class
    protected int mileage; //current reading on the odometer

    /**
     * Constructor to create a Vehicle object
     * @param plate license plate of Vehicle
     * @param obtained date that Vehicle was obtained
     * @param make the make of the Vehicle
     * @param mileage current mileage of Vehicle
     * @param campus the campus associated with Vehicle
     */
    public Vehicle(String plate, Date obtained, Make make, int mileage,  Campus campus) {
        this.plate = plate;
        this.obtained = obtained;
        this.make = make;
        this.mileage = mileage;
        this.campus = campus;
    }

    /**
     * Getter for license plate of vehicle
     * @return license plate of Vehicle
     */
    public String getPlate() {
        return plate;
    }

    /**
     * Getter for the date the Vehicle was obtained
     * @return obtained date of Vehicle
     */
    public Date getObtained() {
        return obtained;
    }

    /**
     * Getter for Make of the Vehicle
     * @return the Make of the Vehicle
     */
    public Make getMake() {
        return make;
    }

    /**
     * Getter for mileage of Vehicle
     * @return current mileage of Vehicle
     */
    public int getMileage() {
        return mileage;
    }

    /**
     * Getter for campus associated with Vehicle
     * @return campus of Vehicle
     */
    public Campus getCampus() {
        return campus;
    }
    /**
     * Setter for new mileage of Vehicle
     * @param mileage new mileage of Vehicle
     */
    public void setMileage(int mileage) {
        this.mileage = mileage;
    }

    /**
     * Sets campus for Vehicle object
     * @param campus campus associated with Vehicle
     */
    public void setCampus(Campus campus) {
        this.campus = campus;
    }

    /**
     * Calculates base charge for using the vehicle based on number of miles
     * @param mileageUsed number of miles driven
     * @return base charge amount
     */
    public abstract double charge(int mileageUsed);

    /**
     * Calculates the surcharge for the trip if applicable
     * @param mileageUsed number of miles driven
     * @param surcharge whether a surcharge applies
     * @return surcharge amount, 0 otherwise
     */
    public abstract double surcharge(int mileageUsed, boolean surcharge);

    /**
     * Override of compareTo() used to compare two vehicles based on license plate
     * @param other another Vehicle to compare against
     * @return -1 if first vehicle plate is earlier, 1 if first plate is later, 0 if both are the same
     */
    @Override
    public int compareTo(Vehicle other) {
        if (this.plate.compareTo(other.plate) < 0) {
            return -1;
        }
        else if (this.plate.compareTo(other.plate) > 0) {
            return 1;
        }
        return 0;
    }

    /**
     * Override of toString()
     * Gives String representation of Vehicle object
     * @return String for Vehicle
     */
    @Override
    public abstract String toString();

    /**
     * Override of equals(), checks if two plates are equal
     * @param o   the reference object with which to compare
     * @return true if plates are equal, false if they are not
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Vehicle other = (Vehicle) o;
        return plate.equals(other.plate);
    }
}
