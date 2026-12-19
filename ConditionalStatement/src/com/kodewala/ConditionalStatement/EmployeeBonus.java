package com.kodewala.ConditionalStatement;
import java.util.Scanner;

/**
 * Q2. Employee Bonus System

Create a class EmployeeBonus.

Variables:
- double salary
- int experience
- int performanceRating
Conditions:
- Experience must be at least 3 years.
- Performance rating must be at least 8.
- Salary must be below ₹60,000.
If all conditions are satisfied, provide a bonus.
 */

public class EmployeeBonus {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter your salary : ");
		double salary  = sc.nextDouble();
		
		System.out.print("Enter your expericed : ");
		int experience = sc.nextInt();
		
		System.out.print("Enter your performance rating : ");
		int performance = sc.nextInt();
		
		
		String result = (experience >= 3) && (performance >= 8 && performance < 10) && (salary < 60000 ) ?  "You are eligible for bonus " : "You are not eligible for bonus because You are not full filling the criteria ";
		
	        System.out.println("Is Eleigible for bonus ? "+result );

	}

}
