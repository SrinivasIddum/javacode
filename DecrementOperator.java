package dc;

public class DecrementOperator {

	public static void main(String[] args) {
		// ++ is called decrement operator
		
		/*int a = 10;
		System.out.println(a);
				
		a--;      //a=a-1;
		System.out.println(a);*/
				
				
		// case2: Post decrement, 
		//1st assignment after decrement will happen
				
		/*int a=100;
		int res=a--;
		System.out.println(res);    //100
		System.out.println(a);      //99*/
				
				
		// case3: Pre decrement, 
		//1st decrement after assignment will happen
				
		int a=100;
		int res=--a;
		System.out.println(res);    //99
		System.out.println(a);      //99
				
				
				
				
				
				
				
				
	}

}
