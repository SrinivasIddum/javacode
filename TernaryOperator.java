package dc;

public class TernaryOperator {

	public static void main(String[] args) {
		
		// Ternary or Conditional operator
		// var=exp ? result1 : result2;
		
		//Example 1
		/*int a=200, b=100;
		int x=(a<b) ? a:b;
		System.out.println(x);    //100*/
		
		//Example 2
		/*int x=(9==1) ? 100:50;
		System.out.println(x);   //50*/
		
		//Example 3
		/*int person_age=10;
		String x=(person_age >= 18) ? "Eligible" : "Not";
		System.out.println(x);*/
		
		//Swapping of 2 numbers
		/*int a = 3;
        int b = 6;

        System.out.println("Before swapping:a=" + a +", b="+ b);
        
        a=a+b;
        
        b=a-b;
        a=a-b;
        
        System.out.println("After swapping: a=" + a +", b=" + b);*/
		
		// var=exp ? value1:value2
		String name= "Vas";
		String ss=name.equals("Vas") ? "Yes it's me Vas" :"It's not Sriniva, me Srivalli";
		
        System.out.println(ss);
        
        

	}

}
