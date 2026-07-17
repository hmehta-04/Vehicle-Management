package com.example.project3.project2;

/**
 * Campus enum represents the different campuses where vehicles can be picked up and dropped off
 * Each campus is associated with a city name
 * @author Vaishvi Patel, Himani Mehta
 */

public enum Campus {
    /** Busch Campus */
    BUSCH("New Brunswick"),
    /** Camden Campus */
    CAMDEN("Camden"),
    /** Cook Campus */
    COOK("New Brunswick"),
    /** Livingston Campus */
    LIVINGSTON("New Brunswick"),
    /** Newark Campus */
    NEWARK("Newark");

    /** Cities campuses belong to */
    private final String city;

    /** Getters and setters for city
     * @param city String representing city
     */
    Campus(String city) {
        this.city = city;
    }

    /**
     * Gives the city campus belongs to
     * @return the city of the campus
     */
    public String getCity() {
        return city;
    }

    /**
     * Overrides the toString() method in order to properly print the names of cities and campuses
     */
    @Override
    public String toString() {
        // Capitalize first letter, lowercase the rest
        String lower = this.name().toLowerCase();
        return Character.toUpperCase(lower.charAt(0)) + lower.substring(1);
    }
}