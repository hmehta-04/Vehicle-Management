package com.example.project3.util;
import com.example.project3.project2.*;


/**
 * Provides static methods for sorting collections of objects
 * Vehicle, Booking, and Trip objects
 * Sorting is done depending on the entity being sorted
 * @author Vaishvi Patel, Himani Mehta
 */
public class Sort {

    /**
     * Sorts a list of Vehicle objects by city, make, and obtained date
     * @param list unsorted list of vehicles
     * @return new List of vehicles sorted by city, then make, then obtained date
     */
    public static List<Vehicle> sortFleet(List<Vehicle> list) {
        List<Vehicle> sortedList = new List<>();
        for (Vehicle v : list) {
            sortedList.add(v);
        }

        // selection sort by city, then make, then date obtained
        for(int i = 0; i < list.size()-1; i++) {
            int min = i;
            for(int j = i+1; j < list.size(); j++) {
                String city1 = sortedList.get(j).getCampus().getCity();
                String city2 = sortedList.get(min).getCampus().getCity();
                int cityCompare = city1.compareTo(city2);

                // if city is same
                if(cityCompare < 0) {
                    min = j;
                }
                if(cityCompare == 0) {
                    int makeCompare = sortedList.get(j).getMake().compareTo(sortedList.get(min).getMake());
                    if(makeCompare < 0 ||  makeCompare == 0 && sortedList.get(j).getObtained().compareTo(sortedList.get(min).getObtained()) < 0) {
                        min = j;
                    }
                }
            }
            //swap
            Vehicle temp = sortedList.get(min);
            sortedList.set(min, sortedList.get(i));
            sortedList.set(i, temp);
        }
        return  sortedList;
    }

    /**
     * Sorts a list of Booking objects by city, plate, and start date
     * @param list unsorted list of bookings
     * @return new List of bookings sorted by city, then plate, then start date
     */
    public static List<Booking> sortBookingByCity(List<Booking> list) {
        List<Booking> sortedList = new List<>();
        for (Booking b : list) {
            sortedList.add(b);
        }

        // selection sort by city, then make, then date obtained
        for(int i = 0; i < list.size()-1; i++) {
            int min = i;
            for(int j = i+1; j < list.size(); j++) {
                String city1 = sortedList.get(j).getVehicle().getCampus().getCity();
                String city2 = sortedList.get(min).getVehicle().getCampus().getCity();
                int cityCompare = city1.compareTo(city2);

                // if city is same
                if(cityCompare < 0) {
                    min = j;
                }
                if(cityCompare == 0) {
                    int plateCompare = sortedList.get(j).getVehicle().getPlate().compareTo(sortedList.get(min).getVehicle().getPlate());
                    if(plateCompare < 0 ||  plateCompare == 0 && sortedList.get(j).getBegin().compareTo(sortedList.get(min).getBegin()) < 0) {
                        min = j;
                    }
                }
            }
            //swap
            Booking temp = sortedList.get(min);
            sortedList.set(min, sortedList.get(i));
            sortedList.set(i, temp);
        }
        return sortedList;
    }

    /**
     * Sorts a list of Booking objects by department and employee
     * @param list unsorted list of bookings
     * @return new {@link List} of bookings sorted by department, then employee
     */
    public static List<Booking> sortBookingByDept(List<Booking> list) {
        List<Booking> sortedList = new List<>();
        for (Booking b : list) {
            sortedList.add(b);
        }

        for(int i = 0; i < list.size()-1; i++) {
            int min = i;
            for(int j = i+1; j < list.size(); j++) {
                Department dept1 = sortedList.get(j).getEmployee().getDepartment();
                Department dept2 = sortedList.get(min).getEmployee().getDepartment();
                int deptCompare = dept1.compareTo(dept2);

                Employee emp1 = sortedList.get(j).getEmployee();
                Employee emp2 = sortedList.get(min).getEmployee();
                int empCompare = emp1.compareTo(emp2);

                String plate1 = sortedList.get(j).getVehicle().getPlate();
                String plate2 = sortedList.get(min).getVehicle().getPlate();
                int plateCompare = plate1.compareTo(plate2);

                if((deptCompare < 0) || (deptCompare == 0 && empCompare < 0)) {
                    min = j;
                }
            }
            Booking temp = sortedList.get(min);
            sortedList.set(min, sortedList.get(i));
            sortedList.set(i, temp);
        }
        return sortedList;
    }

    /**
     * Sorts a list of Trip objects by plate and end date
     * @param list unsorted list of trips
     * @return new List of trips sorted by vehicle plate, then end date
     */
    public static List<Trip> sortTripByPlate(List<Trip> list) {
        List<Trip> sortedList = new List<>();
        for (Trip t : list) {
            sortedList.add(t);
        }
        for(int i = 0; i < list.size()-1; i++) {
            int min = i;
            for(int j = i+1; j < list.size(); j++) {
                String plate1 = sortedList.get(j).getBooking().getVehicle().getPlate();
                String plate2 = sortedList.get(min).getBooking().getVehicle().getPlate();
                int plateCompare = plate1.compareTo(plate2);
                if(plateCompare < 0 ||  plateCompare == 0 && sortedList.get(j).getBooking().getEnd().compareTo(sortedList.get(min).getBooking().getEnd()) < 0) {
                    min = j;
                }
            }
            Trip temp = sortedList.get(min);
            sortedList.set(min, sortedList.get(i));
            sortedList.set(i, temp);
        }
        return sortedList;
    }

    /**
     * Sorts list of Trip objects by the department of associated employee
     * @param list unsorted list of trips
     * @return new List of trips sorted by department
     */
    public static List<Trip> sortTripByDepartment(List<Trip> list) {
        List<Trip> sortedList = new List<>();
        for (Trip t : list) {
            sortedList.add(t);
        }
        for(int i = 0; i < list.size()-1; i++) {
            int min = i;
            for(int j = i+1; j < list.size(); j++) {
                Department dept1 = sortedList.get(j).getBooking().getEmployee().getDepartment();
                Department dept2 = sortedList.get(min).getBooking().getEmployee().getDepartment();
                int plateCompare = dept1.compareTo(dept2);
                if(plateCompare < 0) {
                    min = j;
                }
            }
            Trip temp = sortedList.get(min);
            sortedList.set(min, sortedList.get(i));
            sortedList.set(i, temp);
        }
        return sortedList;
    }
}