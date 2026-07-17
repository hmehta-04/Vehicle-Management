package com.example.project3;

import com.example.project3.project2.*;
import com.example.project3.util.*;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.stage.FileChooser;

import java.io.File;
import java.io.FileNotFoundException;
import java.time.DateTimeException;
import java.time.LocalDate;
import java.util.Calendar;
import java.util.Scanner;
import java.time.format.DateTimeFormatter;

//scene control
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;

import static com.example.project3.util.Sort.*;

/**
 * Controller class for VMS
 * Manages UI interactions between Fleet, Reservation, and TripList
 * @author Vaishvi Patel, Himani Mehta
 */
public class Controller {

    private Fleet fleet = new Fleet();
    private Reservation reservation = new Reservation();
    private TripList tripList = new TripList();

    // vehicle management tab
    @FXML private TextField managementLicensePlate;
    @FXML private DatePicker dateManagement;
    @FXML private ComboBox<Campus> managementCampus;
    @FXML private ToggleGroup makeGroup;
    @FXML private TextField managementMileage;

    // vehicle reservation tab
    @FXML private DatePicker reservationBeginningDate;
    @FXML private DatePicker reservationEndingDate;
    @FXML private ComboBox<Vehicle> reservationVehicle;
    @FXML private ComboBox<Employee> reservationEmployee;
    @FXML private ComboBox<Campus> reservationDropoff;

    //vehicle return tab
    @FXML private DatePicker returnEndingDate;
    @FXML private ComboBox<Vehicle> returnVehicle;
    @FXML private TextField returnMileage;

    //vehicle reports tab
    @FXML private ComboBox<String> printFleet;
    @FXML private ComboBox<String> printReservations;
    @FXML private ComboBox<String> printTrips;

    @FXML private TextArea outputArea;
    @FXML private ObservableList<Vehicle> vehicles;

    /**
     * Initializes controller after the FXML file loads
     * Sets up all combo boxes
     * Configures date pickers with safe date handling
     */
    @FXML
    public void initialize() {
        managementCampus.getItems().setAll(Campus.values());
        reservationDropoff.getItems().setAll(Campus.values());
        reservationEmployee.getItems().setAll(Employee.values());

        printFleet.getItems().addAll("Print Fleet");
        printReservations.getItems().addAll("Print by City", "Print by Department");
        printTrips.getItems().addAll("Print TripList", "Print Costs");

        vehicles = FXCollections.observableArrayList();
        reservationVehicle.setItems(vehicles);
        returnVehicle.setItems(vehicles);

        handleSafeDates(dateManagement);
        handleSafeDates(reservationBeginningDate);
        handleSafeDates(reservationEndingDate);
        handleSafeDates(returnEndingDate);
    }

    /**
     * Configures DatePicker with a custom string converter to safely handle date input and formatting
     * @param datePicker DatePicker component to configure
     */
    private void handleSafeDates(DatePicker datePicker) {
        datePicker.setConverter(new javafx.util.StringConverter<>() {
            private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("M/d/yyyy");

            @Override
            public String toString(LocalDate date) {
                if(date != null) {
                    return formatter.format(date);
                }
                else {
                    return "";
                }
            }

            @Override
            public LocalDate fromString(String string) {
                if (string == null || string.trim().isEmpty()) {
                    return null;
                }
                try {
                    return LocalDate.parse(string, formatter);
                } catch (DateTimeException e) {
                    return null;
                }
            }
        });
    }

    /**
     * Handles addition of a new vehicle to the fleet
     * Creates the appropriate vehicle type based on last character of license plate
     */
    @FXML
    private void handleAdd() {
        String plate = managementLicensePlate.getText();
        LocalDate date = dateManagement.getValue();
        RadioButton makeButton = (RadioButton) makeGroup.getSelectedToggle();
        Campus campus = managementCampus.getValue();
        String mileageString = managementMileage.getText();

        // all fields present
        if(plate == null || makeButton == null || campus == null || mileageString == null) {
            outputArea.setText("Please enter all fields.");
            return;
        }
        if (date == null) {
            outputArea.setText("Invalid calendar date.");
            return;
        }

        // check if all fields valid
        Date obtained = new Date(date.getYear(), date.getMonthValue(), date.getDayOfMonth());
        Make make = Make.valueOf(makeButton.getText().toUpperCase());
        try {
            int mileage = Integer.parseInt(mileageString);
        } catch (NumberFormatException e) {
            outputArea.setText("Mileage must be an integer.");
            return;
        }
        int mileage = Integer.parseInt(mileageString);
        if(plate.length() != 6) {
            outputArea.setText("Plate must be exactly 6 characters");
            return;
        }
        if(mileage <= 0) {
            outputArea.setText("Invalid mileage.");
            return;
        }

        String firstFive = plate.substring(0, 5);
        if(!firstFive.matches("[0-9]{5}")){
            outputArea.setText("First 5 characters must be numbers.");
            return;
        }

        Calendar dateToCompare = Calendar.getInstance();
        dateToCompare.set(Calendar.YEAR, obtained.getYear());
        dateToCompare.set(Calendar.MONTH, obtained.getMonth()-1);
        dateToCompare.set(Calendar.DAY_OF_MONTH, obtained.getDay());

        if(!obtained.isValid()) {
            outputArea.setText("Invalid date.");
            return;
        }
        if (dateToCompare.after(Calendar.getInstance())) {
            outputArea.setText("Date is today or a future date.");
            return;
        }

        if(plate.charAt(plate.length()-1) == 'S') {
            Sedan sedan = new Sedan(plate, obtained, make, mileage, campus);
            if(!fleet.contains(sedan)) {
                fleet.add(sedan);
                vehicles.add(sedan);
                outputArea.setText(sedan.getPlate() + " has been added to the fleet.");
            }
        } else if(plate.charAt(plate.length()-1) == 'D') {
            Utility utility = new Utility(plate, obtained, make, mileage, campus);
            if(!fleet.contains(utility)) {
                fleet.add(utility);
                vehicles.add(utility);
                outputArea.setText(utility.getPlate() + " has been added to the fleet.");
            }
        } else if(plate.charAt(plate.length()-1) == 'X') {
            Truck truck = new Truck(plate, obtained, make, mileage, campus);
            if(!fleet.contains(truck)) {
                fleet.add(truck);
                vehicles.add(truck);
                outputArea.setText(truck.getPlate() + " has been added to the fleet.");
            }
        } else {
            outputArea.setText("Last character is not a valid vehicle type.");
        }
    }

    /**
     * Handles loading vehicles from text file into fleet
     * Adds new vehicles to the fleet then updates observable list of vehicles
     */
    @FXML
    private void handleLoadVehicles() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Select Vehicle File");
        fileChooser.getExtensionFilters().addAll(new FileChooser.ExtensionFilter("Text Files", "*.txt"),
                new FileChooser.ExtensionFilter("All Files", "*.*")
        );

        File file = fileChooser.showOpenDialog(null);
        if (file == null) {
            outputArea.setText("No file selected.");
            return;
        }

        Scanner scanner;
        try {
            scanner = new Scanner(file);
            int before = fleet.size();
            fleet.load(scanner);
            int after = fleet.size();

            vehicles.clear();
            for (int i = 0; i < fleet.size(); i++) {
                vehicles.add(fleet.get(i));
            }

            int newVehicles = after - before;
            outputArea.setText(newVehicles + " vehicles loaded.");

        } catch (FileNotFoundException e) {
            outputArea.setText("File not found.");
        }
    }

    /**
     * Handles deletion of a vehicle from fleet
     * Checks if vehicle exists in fleet and has no existing bookings before removal
     */
    @FXML
    private void handleDelete() {
        String plate = managementLicensePlate.getText();
        if(plate == null) {
            outputArea.setText("Missing data tokens for removing a vehicle.");
            return;
        }
        if(plate.length() != 6) {
            outputArea.setText("License plate number must be exactly 6 characters.");
            return;
        }

        Vehicle vehicleToRemove = fleet.getByPlate(plate);
        if(reservation.contains(reservation.getByPlate(plate))) {
            outputArea.setText(vehicleToRemove.getPlate() + " has existing bookings; cannot be removed.");
            return;
        }
        if (!fleet.contains(vehicleToRemove)) {
            outputArea.setText(vehicleToRemove.getPlate() + " is not in the fleet.");
            return;
        }
        fleet.remove(vehicleToRemove);
        vehicles.remove(vehicleToRemove);
        outputArea.setText(vehicleToRemove.getPlate() + " has been removed from the fleet.");
    }

    /**
     * Handles creation of new vehicle booking
     * Adds booking to reservation system if all validations pass
     */
    @FXML
    private void handleBooking() {
        LocalDate beginningDate = reservationBeginningDate.getValue();
        LocalDate endingDate = reservationEndingDate.getValue();
        Vehicle vehicle = reservationVehicle.getValue();
        Employee employee = reservationEmployee.getValue();
        Campus dropoff = reservationDropoff.getValue();

        if(vehicle == null || employee == null || dropoff == null) {
            outputArea.setText("Please fill all fields.");
            return;
        }
        if(beginningDate == null || endingDate == null) {
            outputArea.setText("Please enter valid dates.");
            return;
        }

        Calendar start = Calendar.getInstance();
        start.set(Calendar.YEAR, beginningDate.getYear());
        start.set(Calendar.MONTH, beginningDate.getMonthValue()-1);
        start.set(Calendar.DAY_OF_MONTH, beginningDate.getDayOfMonth());

        Calendar end = Calendar.getInstance();
        end.set(Calendar.YEAR, endingDate.getYear());
        end.set(Calendar.MONTH, endingDate.getMonthValue()-1);
        end.set(Calendar.DAY_OF_MONTH, endingDate.getDayOfMonth());

        Date beginning = new Date(beginningDate.getYear(), beginningDate.getMonthValue(), beginningDate.getDayOfMonth());
        Date ending = new Date(endingDate.getYear(), endingDate.getMonthValue(), endingDate.getDayOfMonth());

        // check if booking is valid
        if(!beginning.isValid()) {
            outputArea.setText("Beginning date is not a valid calendar date");
            return;
        }

        Calendar today = Calendar.getInstance();
        if(start.before(today)){
            outputArea.setText("Beginning date is not today or a future date.");
            return;
        }

        Calendar threeMonths = Calendar.getInstance();
        threeMonths.add(Calendar.MONTH, 3);
        if(start.after(threeMonths)){
            outputArea.setText("Beginning date beyond 3 months.");
            return;
        }

        if(!(ending.isValid())){
            outputArea.setText("Ending date is not a valid calendar date.");
            return;
        }

        if(end.before(start)){
            outputArea.setText("Ending date must be equal or after the beginning date ");
            return;
        }

        Calendar maxEnd = (Calendar) start.clone();
        maxEnd.add(Calendar.DAY_OF_MONTH, 6);  // Start + 6 days = 7 days total
        if(end.after(maxEnd)){
            outputArea.setText("Duration more than a week.");
            return;
        }

        for(int i = 0; i < reservation.size(); i++){
            Booking exists = reservation.get(i);
            if(exists.getVehicle().getPlate().equals(vehicle.getPlate())){
                if(datesOverlap(exists.getBegin(), exists.getEnd(), beginning, ending)){
                    outputArea.setText("Booking not available");
                    return;
                }
            }
        }

        for(int i = 0; i < reservation.size(); i++){
            Booking existing = reservation.get(i);

            if(existing.getEmployee().equals(employee)){
                Date existingStart = existing.getBegin();
                Date existingEnd = existing.getEnd();
                boolean overlap = datesOverlap(beginning, ending, existingStart, existingEnd);

                if (overlap) {
                    outputArea.setText("Employee has existing booking conflicting with given dates");
                    return;
                }
            }
        }

        // add booking if valid
        Booking booking = new Booking(beginning, ending, employee, vehicle, dropoff);
        if(reservation.contains(booking)) {
            outputArea.setText("Booking already exists.");
        }
        else {
            reservation.add(booking);
            outputArea.setText("Booked.");
        }
    }

    /**
     * Handles cancellation of existing vehicle reservation
     * Removes the booking from the reservation system if found
     */
    @FXML
    private void handleCancel() {

        LocalDate endingDate = reservationEndingDate.getValue();
        Vehicle vehicle = reservationVehicle.getValue();

        if(endingDate == null) {
            outputArea.setText("Please enter valid date.");
            return;
        }
        if(vehicle == null) {
            outputArea.setText("Please give license plate.");
            return;
        }

        Date ending = new Date(endingDate.getYear(), endingDate.getMonthValue(), endingDate.getDayOfMonth());

        Booking bookingToCancel = reservation.getByPlateAndEndDate(vehicle.getPlate(), ending);
        if(!reservation.contains(bookingToCancel)) {
            outputArea.setText("Booking cannot be found");
        }
        else {
            reservation.remove(bookingToCancel);
            outputArea.setText("Booking has been cancelled");
        }
    }

    /**
     * Handles return of a vehicle from completed trip
     * Creates Trip record, updates vehicle's mileage and campus location, and removes booking from reservation
     */
    @FXML
    private void handleReturn() {
        LocalDate endDate = returnEndingDate.getValue();
        Vehicle vehicle = returnVehicle.getValue();
        String mileageString = returnMileage.getText();

        if(vehicle == null || mileageString == null) {
            outputArea.setText("Please fill all fields");
            return;
        }
        if(endDate == null) {
            outputArea.setText("Please enter valid date.");
            return;
        }

        Date ending = new Date(endDate.getYear(), endDate.getMonthValue(), endDate.getDayOfMonth());
        try{
            int mileage = Integer.parseInt(mileageString);
        } catch (NumberFormatException e) {
            outputArea.setText("Mileage must be integer.");
            return;
        }
        int mileage = Integer.parseInt(mileageString);
        Booking match =reservation.getByPlateAndEndDate(vehicle.getPlate(), ending);
        if(match == null) {
            outputArea.setText("Cannot find booking.");
        } else if (!ending.equals(reservation.getEarliestEndingDate())) {
            outputArea.setText("Returning not in order of ending date.");
        } else if (mileage <= 0) {
            outputArea.setText("Invalid mileage.");
        } else if (mileage <= match.getVehicle().getMileage()) {
            outputArea.setText("Ending mileage cannot be less than starting mileage.");
        } else {
            Trip trip = new Trip(match, match.getVehicle().getMileage(), mileage);
            tripList.add(trip);
            outputArea.setText("Trip completed.");
            match.getVehicle().setMileage(mileage);
            match.getVehicle().setCampus(match.getDropoff());
            reservation.remove(match);
        }
    }

    /**
     * Handles print command execution based on user selection
     * Validates that exactly one print option is selected from available options
     * Prints according to chosen method
     */
    @FXML
    private void handlePrint() {
        String command = null;
        if(printFleet.getValue() == null && printReservations.getValue() == null && printTrips.getValue() == null) {
            outputArea.setText("Please choose an option.");
            return;
        } else if (printFleet.getValue() != null && printReservations.getValue() == null && printTrips.getValue() == null) {
            command = printFleet.getValue();
        } else if (printFleet.getValue() == null && printReservations.getValue() != null && printTrips.getValue() == null) {
            command = printReservations.getValue();
        } else if ((printFleet.getValue() == null && printReservations.getValue() == null && printTrips.getValue() != null)) {
            command = printTrips.getValue();
        } else {
            outputArea.setText("Please choose only one option.");
            return;
        }

        if(command.equals("Print Fleet")) {
            printFleet();
        } else if(command.equals("Print by City")) {
            printReservationByCity();
        } else if (command.equals("Print by Department")) {
            printReservationByDept();
        } else if(command.equals("Print TripList")) {
            printTripList();
        } else if(command.equals("Print Costs")) {
            printCharges();
        }
    }

    /**
     * Prints fleet of vehicles to output area
     * Vehicles sorted by location, make, and date obtained
     */
    @FXML
    public void printFleet() {
        List<Vehicle> sortedFleet = sortFleet(fleet);
        if(sortedFleet.isEmpty()){
            outputArea.setText("There is no vehicle in the fleet.");
        } else {
            outputArea.setText("*List of vehicles in the fleet, ordered by location/make/date obtained.\n");
            for (Vehicle vehicle : sortedFleet) {
                outputArea.appendText(vehicle.toString() + "\n");
            }
            outputArea.appendText("*end of list.");
        }
    }

    /**
     * Prints all reservations to output area
     * Sorted by city location, license plate, and beginning date
     */
    @FXML
    public void printReservationByCity() {
        List<Booking> sortedReservation = sortBookingByCity(reservation);
        if(sortedReservation.isEmpty()){
            outputArea.setText("There is no booking record.");
        }else{
            outputArea.setText("*List of reservations ordered by location/license plate/beginning date.\n");
            for (Booking booking : sortedReservation) {
                outputArea.appendText(booking.toString() + "\n");
            }
            outputArea.appendText("*end of list.");
        }
    }

    /**
     * Prints all reservations to output area
     * Sorted by department and employee
     */
    @FXML
    public void printReservationByDept() {
        List<Booking> sortedReservation = sortBookingByDept(reservation);
        if(sortedReservation.isEmpty()){
            outputArea.setText("There is no booking record.");
        }else{
            outputArea.setText("*List of reservations ordered by department and employee.\n");
            Department currentDept = null;
            for (Booking booking : sortedReservation) {
                if(currentDept != booking.getEmployee().getDepartment()) {
                    currentDept = booking.getEmployee().getDepartment();
                    outputArea.appendText("--" + formatDepartmentName(currentDept) + "--\n");
                }
                outputArea.appendText("\t" + booking.toString() + "\n");
            }
            outputArea.appendText("*end of list.");
        }
    }

    /**
     * Prints all completed trips to output area
     * Sorted by license plate and ending date
     */
    @FXML
    public void printTripList() {
        if(tripList.isEmpty()){
            outputArea.setText("There is no completed trips.");
        }else {
            List<Trip> sortedTripList = sortTripByPlate(tripList);
            outputArea.setText("*List of completed trips ordered by license plate and ending date.\n");
            for (Trip trip : sortedTripList) {
                outputArea.appendText(trip.toString() + "\n");
            }
            outputArea.appendText("*end of list.");
        }
    }

    /**
     * Prints all charges from completed trips
     * Sorted by department
     */
    @FXML
    public void printCharges() {
        List<Trip> sortedTripList = sortTripByDepartment(tripList);
        if(sortedTripList.isEmpty()){
            outputArea.setText("There is no archived trips for the cost report.");
        }else {
            outputArea.setText("*List of charges ordered by department.\n");
            Department currentDept = null;
            double departmentTotal = 0;
            for (Trip trip : sortedTripList) {
                if (currentDept != trip.getBooking().getEmployee().getDepartment()) {
                    if(currentDept != null) {
                        outputArea.appendText("  <*>Department total: $ " + String.format("%,.2f", departmentTotal) + "\n");
                        departmentTotal = 0;
                    }
                    currentDept = trip.getBooking().getEmployee().getDepartment();
                    outputArea.appendText("--" + formatDepartmentName(currentDept) + "--\n");
                }
                outputArea.appendText(trip.toString() + "\n");
                int mileageUsed = trip.getEndMileage() - trip.getBeginMileage();
                double tripTotal = 0.0;
                if (trip.isSurcharge()) {
                    double total = trip.getBooking().getVehicle().charge(mileageUsed) + trip.getBooking().getVehicle().surcharge(mileageUsed, true);
                    tripTotal += total;
                    outputArea.appendText("\t\t[charge: $" + String.format("%.2f", trip.getBooking().getVehicle().charge(mileageUsed)) + "] [surcharge: $" + String.format("%.2f", trip.getBooking().getVehicle().surcharge(mileageUsed, true)) +
                            "] [total charge: $" + String.format("%.2f", total) + "]\n");
                } else {
                    tripTotal += trip.getBooking().getVehicle().charge(mileageUsed);
                    outputArea.appendText("\t\t[charge: $" + String.format("%.2f", trip.getBooking().getVehicle().charge(mileageUsed)) + "] [surcharge: no] [total charge: $" + String.format("%.2f", trip.getBooking().getVehicle().charge(mileageUsed)) + "\n");
                }
                departmentTotal +=  tripTotal;
            }

            if (currentDept != null) {
                outputArea.appendText("  <*>Department total: $ " + String.format("%,.2f", departmentTotal) + "\n");
            }

            outputArea.appendText("*end of list.");
        }
    }

    /**
     * Exits application when button is pressed
     * Triggers Platform.exit()
     */
    @FXML
    private void exit() {
        Platform.exit();
    }

    /**
     * Clears all selections in print report combo boxes
     * Resets back to default unselected state
     */
    @FXML
    private void clear() {
        printFleet.getSelectionModel().clearSelection();
        printFleet.setValue(null);
        printReservations.getSelectionModel().clearSelection();
        printReservations.setValue(null);
        printTrips.getSelectionModel().clearSelection();
        printTrips.setValue(null);
    }

    /**
     * Determines whether two date ranges overlap
     * @param start1 the start of the first range
     * @param end1 the end date of the first range
     * @param start2 the start date of the second range
     * @param end2 the end date of the second range
     * @return true if the date ranges overlap, false otherwise
     */
    private boolean datesOverlap(Date start1, Date end1, Date start2, Date end2) {
        return !(end1.compareTo(start2) < 0 || end2.compareTo(start1) < 0);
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