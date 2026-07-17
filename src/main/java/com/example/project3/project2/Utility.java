package com.example.project3.project2;
import com.example.project3.util.*;

/**\
 * Utility class represents a utility vehicle in the fleet system
 * Extends vehicle class and defines cost for utility vehicles and per mile charges and surcharges
 * @author Vaishvi Patel, Himani Mehta
 */
public class Utility extends Vehicle {

    /** Charge per mile for a utility vehicle. */
    private static final double CHARGE_PER_MILE = 1.99;
    /** Surcharge rate per mile for a utility vehicle. */
    private static final double SURCHARGE = 0.3;
    /** Maximum surcharge cap for a utility vehicle. */
    private static final double SURCHARGE_MAX = 35.99;

    /**
     * Constructor to create a Vehicle object
     *
     * @param plate    license plate of Utility
     * @param obtained date that Utility was obtained
     * @param make     the make of the Utility
     * @param mileage  current mileage of Utility
     * @param campus    campus associated with Utility
     */
    public Utility(String plate, Date obtained, Make make, int mileage, Campus campus) {
        super(plate, obtained, make, mileage, campus);
    }

    /**
     * Calculates the base charge for a trip based on mileage used
     * @param mileageUsed the number of miles driven
     * @return total base charges for the trip
     */
    @Override
    public double charge(int mileageUsed) {
        return CHARGE_PER_MILE*mileageUsed;
    }

    /**
     * Calculates the surcharge for the trip if applicable
     * @param mileageUsed number of miles driven
     * @param surcharge whether or nto surcharge should be applied
     * @return surcharge amount if applicable, 0 otherwise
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
     * Formatted string representation of the utility vehicle
     * @return utility vehicle data toString()
     */
    @Override
    public String toString() {
        return plate + "[" + super.getMake() + ":utility] " + super.getObtained() + " [mileage:" + super.getMileage() + "] [" + super.getCampus() + ":" + super.getCampus().getCity() + "]";
    }
}
