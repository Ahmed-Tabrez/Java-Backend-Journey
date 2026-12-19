package com.kodewala.ConditionalStatement;
import java.util.Scanner;

/**
 * Part 1: Intermediate Questions
Try writing the programs yourself. No solutions for now.

Q1. Student Admission System

Create a class StudentAdmission.

Variables:
- int age
- double marks
- boolean entranceExamPassed
Conditions:
- Age must be at least 18.
- Marks must be at least 60%.
- Entrance exam must be passed.
Print:
- Eligible for admission.
- Not eligible for admission.
 */

public class StudentAddmission {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.print("Enter your age : ");
		int age = sc.nextInt();
		
		System.out.print("Enter your marks : ");
        int marks = sc.nextInt();
        
        String entranceExamPassed = (age >= 18 && marks >=60) ? "Elegible for addmission" : "Not eligbile for addmission";
        System.out.println("Is Entrance Exam Passed ? "+entranceExamPassed);
        
	}

}
