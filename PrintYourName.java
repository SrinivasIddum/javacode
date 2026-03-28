package assignmentsFrom_1_to_10;

import java.util.Scanner;

public class PrintYourName 
{

	public static void main(String[] args) 
	{
		System.out.println("Please enter your name: ");
		Scanner sc=new Scanner(System.in);
		String name=sc.next();
		
		System.out.println("You are name is: "+name);
		sc.close();

	}

}
