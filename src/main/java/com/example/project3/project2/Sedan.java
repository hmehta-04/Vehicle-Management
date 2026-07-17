package com.example.project3.project2;
import com.example.project3.util.*;

/**
 * Sedan class represents a sedan vehicle type in the fleet
 * Extends vehicle class and defines different charges
 * @author Vaishvi Patel, Himani Mehta
 */
public class Sedan extends Vehicle {

    /*** Base charge per mile for a sedan*/
    private static final double CHARGE_PER_MILE = 1.79;
    /*** Surcharge rate per mile for a sedan*/
    private static final double SURCHARGE = 0.25;
    /*** Maximum surcharge that can be applied*/
    private static final double SURCHARGE_MAX = 32.99;

    /**
     * Constructor to create a Sedan object
     * @param plate    license plate of Sedan
     * @param obtained date that Sedan was obtained
     * @param make     the make of the Sedan
     * @param mileage  current mileage of Sedan
     * @param campus    campus associated with Sedan
     */
    public Sedan(String plate, Date obtained, Make make, int mileage, Campus campus) {
        super(plate, obtained, make, mileage, campus);
    }

    /**
     * Calculates the total charge based on the mileage used
     * @param mileageUsed number of miles driven
     * @return total charge for the trip
     */
    @Override
    public double charge(int mileageUsed) {
        return mileageUsed * CHARGE_PER_MILE;
    }

    /**
     * Calculates the applicable surcharge for the trip
     * Capped at a maximum amount
     * @param mileageUsed number of miles driven
     * @param surcharge whether surcharge applies
     * @return surcharge amount, 0 if not applicable
     */
    @Override
    public double surcharge(int mileageUsed, boolean surcharge) {
        if (surcharge) {
            double surchargeRate = SURCHARGE*mileageUsed;
            if(surchargeRate < SURCHARGE_MAX){
                return surchargeRate;
            } else {
                return SURCHARGE_MAX;
            }
        }
        return 0;
    }

    /**
     * Returns a string representation of the sedan
     * @return a formatted string describing the sedan
     */
    @Override
    public String toString() {
        return plate + "[" + super.getMake() + ":sedan] " + super.getObtained() + " [mileage:" + super.getMileage() + "] [" + super.getCampus() + ":" + super.getCampus().getCity() + "]";
    }
}
