package com.mycompany.csc325_oop_designreview_lab;

/**
 * This class represents a Senior and is a child of Student
 */
public class Senior extends Student {

    /**
     * Constructor for the Student class
     *
     * @param name    : Student Name
     * @param address : Student address
     * @param age     : Student Age
     * @param credits : Amount of Credits a Student has
     * @param GPA     : Students GPA:
     */
    public Senior(String name, String address, short age, int credits, double GPA) {
        super(name, address, age, credits, GPA);

        // Throws an error if a Senior is created with less than 85 credits.
        if (credits < 85) {
            throw new IllegalArgumentException("Senior must have at least 85 credits.");
        }
    }

    /**
     * Returns Senior Student Information
     */
    @Override
    public String toString() {
        return "Senior Student: " + super.toString();
    }
}
