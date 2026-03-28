package dc;

public class IncrementOperator {

	public static void main(String[] args) {
		// ++ is called increment operator
		
		/*int a = 10;
		System.out.println(a);
		
		a++;      //a=a+1;
		System.out.println(a);*/
		
		
		// case2: Post increment, 
		//1st assignment after increment will happen
		
		int a=10;
		int res=a++;
		//int res=a+1;
		System.out.println(res);    //10
		System.out.println(a);      //11
		
		
		// case3: Pre increment, 
		//1st increment after assignment will happen
				
		/*int a=10;
		int res=++a;
		System.out.println(res);    //11
		System.out.println(a);      //11*/
		
		
		
		

		
		
		
	}

}
