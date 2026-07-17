package com.example.project3.project2;

/**
 * Employee enum represents the employees as well as their departments
 * @author Vaishvi Patel, Himani Mehta
 */
public enum Employee {

    /** Employee named Ceravolo in BAIT department */
    CERAVOLO(Department.BUSINESS_ANALYTICS_INFORMATION_TECHNOLOGY),
    /** Employee named Harper in Electrical Engineering department */
    HARPER(Department.ELECTRICAL_ENGINEERING),
    /** Employee named Kaur in ITI department */
    KAUR(Department.INFORMATION_TECHNOLOGY_INFORMATICS),
    /** Employee named Lim in Electrical Engineering department */
    LIM(Department.ELECTRICAL_ENGINEERING),
    /** Employee named Patel in CS department */
    PATEL(Department.COMPUTER_SCIENCE),
    /** Employee named Ramesh in Math department */
    RAMESH(Department.MATH),
    /** Employee named Taylor in Math department */
    TAYLOR(Department.MATH),
    /** Employee named Zimnes in CS department */
    ZIMNES(Department.COMPUTER_SCIENCE);

    /** Department that employee is part of */
    private final Department department;

    /**
     * Initializes Employee with corresponding department
     * @param department that Employee belongs to
     */
    Employee(Department department) {
        this.department = department;
    }

    /**
     * Getter for the department that Employee belongs to
     * @return department associated with Employee
     */
    public Department getDepartment() {
        return department;
    }
}
