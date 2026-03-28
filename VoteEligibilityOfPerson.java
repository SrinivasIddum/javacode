package assignmentsFrom_1_to_10;

//Assignment 9: WAP to check person can vote only if he/she is 18 or above and should not vote if age is less.

import java.util.Scanner;

public class VoteEligibilityOfPerson
{

	public static void main(String[] args) 
	{
	
		System.out.println("Please enter the voter age: ");
		Scanner sc=new Scanner (System.in);
		int a=sc.nextInt();
		
		if (a == 18)
		{
			System.out.println("The voter age is "+a+" so, Eligible for vote");
		}
		else if (a > 18)
		{
			System.out.println("The voter age is "+a+" so, Eligible for vote");
		}
		
		else
		{
			System.out.println("The voter age is "+a+" so, Not Eligible for vote");
		}
		
		sc.close();

	}

}
