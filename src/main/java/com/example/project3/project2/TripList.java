package com.example.project3.project2;

import com.example.project3.util.*;

import static com.example.project3.util.Sort.*;

/**
 * TripList class stores and manages all completed trips
 * Extends List of objects and provides methods to print trip summaries and detailed cost reports
 * @author Vaishvi Patel, Himani Mehta
 */
public class TripList extends List<Trip>{

    /**
     * Constructs an empty TripList
     */
    public TripList() {
        super();
    }

    /**
     * Prints all completed trips in the system. Trips are sorted by license plate and ending date
     */
    public void printTripList() {
        if(this.isEmpty()){
            System.out.println("There is no completed trips.");
        }else {
            List<Trip> sortedTripList = sortTripByPlate(this);
            System.out.println("*List of completed trips ordered by license plate and ending date.");
            for (Trip trip : sortedTripList) {
                System.out.println(trip);
            }
            System.out.print("*end of list.\n");
        }
    }

    /**
     * Prints a cost report of all completed trips grouped by department
     */
    public void printCharges() {
        List<Trip> sortedTripList = sortTripByDepartment(this);
        if(this.isEmpty()){
            System.out.println("There is no archived trips for the cost report.");
        }else {
            System.out.println("*List of charges ordered by department.");
            Department currentDept = null;
            double departmentTotal = 0;
            for (Trip trip : sortedTripList) {
                if (currentDept != trip.getBooking().getEmployee().getDepartment()) {
                    if(currentDept != null) {
                        System.out.println("  <*>Department total: $ " + String.format("%,.2f", departmentTotal));
                        departmentTotal = 0;
                    }
                    currentDept = trip.getBooking().getEmployee().getDepartment();
                    System.out.println("--" + formatDepartmentName(currentDept) + "--");
                }
                System.out.println(trip);
                int mileageUsed = trip.getEndMileage() - trip.getBeginMileage();
                double tripTotal = 0.0;
                if (trip.isSurcharge()) {
                    double total = trip.getBooking().getVehicle().charge(mileageUsed) + trip.getBooking().getVehicle().surcharge(mileageUsed, true);
                    tripTotal += total;
                    System.out.println("\t\t[charge: $" + String.format("%.2f", trip.getBooking().getVehicle().charge(mileageUsed)) + "] [surcharge: $" + String.format("%.2f", trip.getBooking().getVehicle().surcharge(mileageUsed, true)) +
                            "] [total charge: $" + String.format("%.2f", total) + "]");
                } else {
                    tripTotal += trip.getBooking().getVehicle().charge(mileageUsed);
                    System.out.println("\t\t[charge: $" + String.format("%.2f", trip.getBooking().getVehicle().charge(mileageUsed)) + "] [surcharge: no] [total charge: $" + String.format("%.2f", trip.getBooking().getVehicle().charge(mileageUsed)));
                }
                departmentTotal +=  tripTotal;
            }

            if (currentDept != null) {
                System.out.println("  <*>Department total: $ " + String.format("%,.2f", departmentTotal));
            }

            System.out.println("*end of list.\n");
        }
    }

    /**
     * formatDepartmentName() formats Department enum values to String values
     * For use in printByDept()
     * @param dept department enum
     * @return department name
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
