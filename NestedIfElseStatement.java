package assignmentsFrom_1_to_10;
//Assignment 7: nested - if - else block

public class NestedIfElseStatement 
{

	public static void main(String[] args) 
	{
		int a=10;
		int b=220;
		int c=30;
		int d=40;
		
		
		if ((a>b) && (a>c) && (a>d))
		{
			System.out.println("a is the biggest number");
		}
		else if ((b>c) && (b>d) && (b>a))
		{
			System.out.println("b is the biggest number");
		}
		else if ((c>d) && (c>a) && (c>b))
		{
			System.out.println("c is the biggest number");
		}
		else
		{
			System.out.println("d is the biggest number");
		}

	}

}
