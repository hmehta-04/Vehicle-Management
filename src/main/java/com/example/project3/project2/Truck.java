package com.example.project3.project2;
import com.example.project3.util.*;

/**
 * Truck class represents a truck vehicle type in the fleet, extends Vehicle class
 * Defines costs for trucks and per mile charges and surcharges
 * @author Vaishvi Patel, Himani Mehta
 */
public class Truck extends Vehicle {

    /**Charge per mile for a truck*/
    private static final double CHARGE_PER_MILE = 2.99;
    /**Fixed surcharge for a truck when applicable*/
    private static final double SURCHARGE = 39.99;

    /**
     * Constructs a new truck object
     * @param plate the license plate of the truck
     * @param obtained date truck was obtained
     * @param make make of the truck
     * @param mileage mileage of the truck
     * @param campus campus location of the truck
     */
    public Truck(String plate, Date obtained, Make make, int mileage, Campus campus) {
        super(plate, obtained, make, mileage,  campus);
    }

    /**
     * Calculates base charge for a trip based on mileage used
     * @param mileageUsed number of miles driven
     * @return total base charge of the trip
     */
    @Override
    public double charge(int mileageUsed) {
        return CHARGE_PER_MILE*mileageUsed;
    }

    /**
     * Calculates the surcharge for the trip if applicable
     * @param mileageUsed number of miles driven
     * @param surcharge whether or not surcharge should be applied
     * @return surcharge amount if applicable
     */
    @Override
    public double surcharge(int mileageUsed, boolean surcharge) {
        if (surcharge) {
            return SURCHARGE;
        }
        return 0;
    }

    /**
     * Returns a formatted string representation of the truck
     * @return string containing truck data
     */
    @Override
    public String toString() {
        return plate + "[" + super.getMake() + ":truck] " + super.getObtained() + " [mileage:" + super.getMileage() + "] [" + super.getCampus() + ":" + super.getCampus().getCity() + "]";
    }
}