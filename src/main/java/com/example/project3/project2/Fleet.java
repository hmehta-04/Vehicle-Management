package com.example.project3.project2;

import com.example.project3.util.*;

import java.util.Scanner;

import static com.example.project3.util.Sort.*;

/**
 * Fleet class represents a system of all vehicles managed by the system
 * Load the vehicles in from a txt file, search for vehicles by license plate, and print a sorted list of vehicles
 * @author Vaishvi Patel, Himani Mehta
 */
public class Fleet extends List<Vehicle> {

    /**
     * Constructs an empty fleet with no vehicles
     */
    public Fleet() {
        super();
    }

    /**
     * Searches the fleet for a vehcile that matches the specified license plate
     * @param plate the license plate of the vehicle to find
     * @return the vehicle with the given plate if found, null otherwise
     */
    public Vehicle getByPlate(String plate) {
        for(Vehicle v : this) {
            if(v.getPlate().equals(plate)) {
                return v;
            }
        }
        return null;
    }

    /**
     * Loads vehicles from Scanner and adds valid vehicles to the fleet
     * @param scanner contains the vehicle data lines
     * @return the total number of vehicles processed including duplicates ignored
     */
    public int load(Scanner scanner) {
        int vehicleCount = 0;
        while(scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();
            if(line.isEmpty()) continue;

            // get all vehicle info
            String[] vehicleInfo = line.split("\\s+");
            String plate =  vehicleInfo[0];
            String[] dateString = vehicleInfo[1].split("/");
            Date obtained = new Date(Integer.parseInt(dateString[2]), Integer.parseInt(dateString[0]), Integer.parseInt(dateString[1]));
            Make make = Make.valueOf(vehicleInfo[2].toUpperCase());
            int mileage = Integer.parseInt(vehicleInfo[3]);
            Campus campus = Campus.valueOf(vehicleInfo[4].toUpperCase());

            // add vehicles to fleet
            if(plate.charAt(plate.length()-1) == 'S') {
                Sedan sedan = new Sedan(plate, obtained, make, mileage, campus);
                if(!this.contains(sedan)) {
                    this.add(sedan);
                }
                vehicleCount++;
            } else if(plate.charAt(plate.length()-1) == 'D') {
                Utility utility = new Utility(plate, obtained, make, mileage, campus);
                if(!this.contains(utility)) {
                    this.add(utility);
                }
                vehicleCount++;
            } else if(plate.charAt(plate.length()-1) == 'X') {
                Truck truck = new Truck(plate, obtained, make, mileage, campus);
                if(!this.contains(truck)) {
                    this.add(truck);
                }
                vehicleCount++;
            }
        }
        return vehicleCount;
    }

    /**
     * Prints list of vehicles currently in the fleet and are displayed in sorted order by location, make, and date obtained
     */
    public void printFleet() {
        List<Vehicle> sortedFleet = sortFleet(this);
        if(this.isEmpty()){
            System.out.println("There is no vehicle in the fleet.");
        }else {
            System.out.println("*List of vehicles in the fleet, ordered by location/make/date obtained.");
            for (Vehicle vehicle : sortedFleet) {
                System.out.println(vehicle);
            }
            System.out.println("*end of list.\n");
        }
    }
}
