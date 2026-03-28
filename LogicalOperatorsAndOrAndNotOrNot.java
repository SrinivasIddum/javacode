package assignmentsFrom_1_to_10;

//Assignment 8: Logical operators with AND, OR, AND-NOT and Or-not

public class LogicalOperatorsAndOrAndNotOrNot 
{

	public static void main(String[] args) 
	{
		boolean a=true;
		boolean b=false;
		
		System.out.println("a = "+ a);
		System.out.println("b = "+ b);
		
		// AND - true if both are true
		System.out.println("a && b "+ (a && b));
		
		// OR - any one is true, the true
		System.out.println("a || b "+ (a||b));
		
		// AND NOT - (a AND (NOT b))
		System.out.println("a && (!b) "+ (a && (!b)));
		
		// OR NOT - (a OR (NOT b))
		System.out.println("a || (!b) "+ (a || (!b)));

	}

}
