/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.csc325_oop_designreview_lab;
import java.util.*;
/**
 *
 * @author MoaathAlrajab
 */
public class MainClass {

 public static void main(String[] args) {

	 	// Scanner to store user input
		Scanner sc = new Scanner(System.in);

		// Creates a new Senior Student with the parameters defined
	 	Student std1 = new Senior("James","123 Java Street", (short) 21, 90, 3.0);

	 	// Creates a new Freshman Student with the parameters defined
		Freshman std2 = new Freshman("Jeff","1 Broadhollow Road", (short)18, 30, 3.5);

	 	// Creates a new Senior Student with the parameters defined
	 	Senior std3 = new Senior("John", "5 SOLID Street",(short)22, 105, 3.9 );

	  /**
	  * First creates an array of students,
	  * then allows the user to set the students GPA
	  * based on their input, via an enhanced for loop
	   * * incrementing through the students array sequentially.
	  */
	 Student[] students = {std1, std2, std3};

	 for (Student s : students) {
		 System.out.print("Enter GPA for " + s.getName() + ": ");
		 double gpa = sc.nextDouble();
		 s.setGPA(gpa);
	 }

	 for (Student s : students) {
		 System.out.println(s.getName() + "'s GPA is: " + s.getGPA());
	 }

     // Prints out each student's information
	 System.out.println(std1.toString());
	 System.out.println(std2.toString());
	 System.out.println(std3.toString());

	}

}

