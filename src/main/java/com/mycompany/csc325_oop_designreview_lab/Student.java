/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.csc325_oop_designreview_lab;

/**
 *
 * @author MoaathAlrajab
 */

/**
 * Student is a child of Human as indicated by the Student extends Human line
 * This class adds student specific parameters such as credits and GPA
 * Implements the abstract address method from the Human class
 */
public class Student extends Human {
    private String address;
    private int credits;
    private double GPA;

    /**
     * Constructor for the Student class
     *
     * @param name: Student Name
     * @param address: Student address
     * @param age: Student Age
     * @param credits: Amount of Credits a Student has
     * @param GPA: Students GPA:
     */
    public Student(String name, String address, short age, int credits, double GPA) {
        super(name, age);
        this.address = address;
        this.credits = credits;
        this.GPA = GPA;
    }

    /**
     * Gets and returns the student's address
     */
    @Override
    public String getAddress() {
        return address;
    }
    /**
     * Sets the student's address.
     */
    @Override
    public void setAddress(String address) {
        this.address = address;
    }

    /**
     * Sets student's credits
     */
    public void setCredits ( int credits){
        this.credits = credits;
    }

    /**
     * Gets and returns student's credits
     */
    public int getCredits () {
        return credits;
    }

    /**
     * Sets the student's GPA
     */
    public void setGPA ( double GPA){
        this.GPA = GPA;
    }

    /**
     * Gets the student's GPA
     */
    public double getGPA () {
        return GPA;
    }

    /**
     * Returns student information as a string
     */
    @Override
    public String toString() {
        return "Name: " + getName() +
                ", Address: " + getAddress() +
                ", Age: " + getAge() +
                ", Credits: " + getCredits() +
                ", GPA: " + getGPA();
    }
}


