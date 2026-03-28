package assignmentsFrom_1_to_10;
// Assignment 10: Switch case statement 

import java.util.Scanner;

public class SwitchCase 
{

	public static void main(String[] args) 
	{
		System.out.println("Select your name from the list: Ravi, Srinu, Jhanu, Gopi");
		Scanner sc= new Scanner(System.in);
		String name=sc.next();
		
		switch(name)
		{
		case "Ravi":
		{
			System.out.println("You are name is "+name+", welcome back "+name);
			break;
		}
		case "Jhanu":
		{
			System.out.println("You are name is "+name+", welcome back "+name);
			break;
		}
		case "Srinu":
		{
			System.out.println("You are name is "+name+", welcome back "+name);
			break;
		}
		case "Gopi":
		{
			System.out.println("You are name is "+name+", welcome back "+name);
			break;
		}
		
		default:
		{
			System.out.println("Name not found");
		}
		}
		sc.close();

	}

}
