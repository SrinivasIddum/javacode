package assignmentsFrom_1_to_10;

//Assignment 4: Write a program on +,-,*,/ and % operators

public class Operators 
{

	public static void main(String[] args) 
	{
		// +, -, *, /, %
		
		int a=30, b=21;
		int sum=a+b;
		int sub=a-b;
		int mul=a*b;
		double div= (double) a/b;
		int per=a%b;
		
		System.out.println("The sum of a and b: "+sum);
		System.out.println("The subtraction of a and b: "+sub);
		System.out.println("The multiplication of a and b: "+mul);
		System.out.println("The division of a and b: "+div);
		System.out.println("The persetail of a and b: "+per);

	}

}
