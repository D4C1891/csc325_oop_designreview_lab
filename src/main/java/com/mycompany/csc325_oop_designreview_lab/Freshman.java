package com.mycompany.csc325_oop_designreview_lab;

/**
 * This class represents a Freshman Student which is a child of Student
 */
public class Freshman extends Student {

    /**
     * Constructor for the Student class
     *
     * @param name    : Student Name
     * @param address : Student address
     * @param age     : Student age
     * @param credits : Amount of Credits a Student has
     * @param GPA     : Students GPA:
     */
    public Freshman(String name, String address, short age, int credits, double GPA) {
        super(name, address, age, credits, GPA);
    }

    /**
     * Returns Freshman Student Information
     */
    @Override
    public String toString() {
        return "Freshman Student: " + super.toString();
    }

}
