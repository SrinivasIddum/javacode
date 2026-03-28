package assignmentsFrom_1_to_10;

//Assignment 6: if - else - if block

public class IfElseIfStatement 
{

	public static void main(String[] args) 
	{
		int a=100;
		int b=31;
		int c=30;
		
		if((a<b) && (a<c))
		{
			System.out.println("a is the smaller than b and c");
		}
		else if ((b<c) && (b<a))
		{
			System.out.println("b is the smaller then a and c");
		}
		else
		{
			System.out.println("c is the smaller then a and b");
		}

	}

}
