package test;

import java.util.Scanner;

public class ConditionsEx {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int age;
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Enter Your Age :");
		
		age= scanner.nextInt();
		
		if ( age<20 || age<30)
		{
			System.out.println("You are not Eligible for Bank exam");
		}
		
		else if (age==30)
		{
			System.out.println("You are only Eligible for this year");
		}
		
		else
		{
			System.out.println("You are Eligible for bank exam");
		}
	
		scanner.close();
	}

}
