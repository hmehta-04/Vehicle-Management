package com.example.project3.util;
import java.util.Calendar;

/**
 * Date class represents a calendar date with year, month, and day
 * System for booking and date trips
 * @author Vaishvi Patel, Himani Mehta
 */
public class Date implements Comparable<Date> {
    private int year;
    private int month;
    private int day;

    /** Number of years in a quadrennial */
    public static final int QUADRENNIAL = 4;
    /** Number of years in a centennial */
    public static final int CENTENNIAL = 100;
    /** Number of years in a quadricentennial */
    public static final int QUADRICENTENNIAL = 400;
    /** 30 Days in month */
    public static final int DAYS_30 = 30;
    /** 31 Days in month */
    public static final int DAYS_31 = 31;
    /** Number of days in Feb during leap year */
    public static final int NUM_DAYS_FEB_LEAP = 29;
    /** Number of days in Feb during non-leap year */
    public static final int NUM_DAYS_FEB_NON_LEAP = 28;

    /**
     * Constructor for Date with month, day, and year
     * @param year initial year of date
     * @param month initial month of date
     * @param day initial date
     */
    public Date(int year, int month, int day) {
        this.year = year;
        this.month = month;
        this.day = day;
    }

    /**
     * Constructor for date to copy another date
     * @param date date used to compare other date to
     */
    public Date(Date date) {
        this.year = date.year;
        this.month = date.month;
        this.day = date.day;
    }

    /**
     * Getter to get the year
     * @return year of the date object
     */
    public int getYear() {
        return year;
    }

    /**
     * Setter to set the year
     * @param newYear year the object was set to
     */
    public void setYear(int newYear) {
        year = newYear;
    }

    /**
     * Getter to get the month
     * @return month of the date object
     */
    public int getMonth() {
        return month;
    }

    /**
     * Setter to set the month
     * @param newMonth month the object was set to
     */
    public void setMonth(int newMonth) {
        month = newMonth;
    }

    /**
     * Getter to get the day
     * @return day of the date object
     */
    public int getDay() {
        return day;
    }

    /**
     * Setter to set the day
     * @param newDay the day object was set to
     */
    public void setDay(int newDay) {
        day = newDay;
    }

    /**
     * isValid() check if the date entered is valid
     * @return true if valid date, false otherwise
     */
    public boolean isValid() {
        if (year < 1900) {
            return false;
        }
        if ((month < Calendar.JANUARY+1) || (month > Calendar.DECEMBER+1)) {
            return false;
        }

        int numOfDays = 0;
        if (month == Calendar.FEBRUARY+1) {
            if (isLeap(year)) {
                numOfDays = NUM_DAYS_FEB_LEAP;
            }
            else if (!isLeap(year)) {
                numOfDays = NUM_DAYS_FEB_NON_LEAP;
            }
        }
        else {
            numOfDays = switch (month - 1) {
                case Calendar.JANUARY, Calendar.MARCH, Calendar.MAY, Calendar.JULY,
                     Calendar.AUGUST, Calendar.OCTOBER, Calendar.DECEMBER -> DAYS_31;
                case Calendar.APRIL, Calendar.JUNE, Calendar.SEPTEMBER, Calendar.NOVEMBER -> DAYS_30;
                default -> 0;
            };
        }
        return day >= 1 && day <= numOfDays;
    }

    /**
     * isLeap() to check if the year of the date is a leap year
     * @param year given year of the date to check if it is a leap year
     * @return true if leap year, false otherwise
     */
    private boolean isLeap(int year) {
        return (year % QUADRICENTENNIAL == 0) || (year % QUADRENNIAL == 0 && year % CENTENNIAL != 0);
    }

    /**
     * Overrides Java equals, to check if two dates are the same date
     * @param other   the reference object with which to compare
     * @return true if the same date, false if otherwise
     */
    @Override
    public boolean equals(Object other) {
        if (other instanceof Date) {
            return (this.year == ((Date) other).year) && (this.month == ((Date) other).month) &&
                    (this.day == ((Date) other).day);
        }
        return false;
    }

    /**
     * Converts the date to the toString() format
     * @return date in string format
     */
    @Override
    public String toString()
    {
        return month+"/"+day+"/"+year;
    }

    /**
     * compareTo() to check if dates are the same or different from one another
     * @param other date to compare
     * @return integer specifying if the date is less than, equal to, or greater than the date obtained
     */
    @Override
    public int compareTo(Date other) {
        if (this.year != other.year) {
            return this.year - other.year;
        }
        if (this.month != other.month) {
            return this.month - other.month;
        }
        return this.day - other.day;
    }
}