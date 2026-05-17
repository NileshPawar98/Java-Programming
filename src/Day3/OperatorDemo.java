package Day3;

public class OperatorDemo {

	public static void main(String[] args) {

		// 1 Arithemetic Operator
		
		int a =20, b =10;
		
		System.out.println("Sum of A & B is: "+(a+b));
		System.out.println("Diff of A & B is: "+(a-b));
		System.out.println("Multiplication of A & B is: "+(a*b));
		System.out.println("Division of A & B is: "+(a/b));
		System.out.println("Modulo Division of A & B is: "+(a%b));
		
		// 2 Relational/Comparison Operator > >= < <= != ==
		// returns boolean value - True/false
		
		System.out.println(a>b);  //true
		System.out.println(a<b);  //False
		System.out.println(a>=b);  //true
		System.out.println(a<=b);  //false
		b=20;
		System.out.println(a>=b);  //true
		System.out.println(a<=b);  //true
		
		System.out.println(a!=b);  //false
		System.out.println(a==b);  //true
		
		boolean res=a>b;
		System.out.println(res);   
		//26.06
		
		// 3 Logical Operator   &&  || !
		// returns boolean value - true/false
		// works between 2 boolean values
		
		
		boolean x =true;
		boolean y = false;
		
		System.out.println(x && y);   	// false
		System.out.println(x || y);   	// true
		System.out.println(!x);  		// false
		System.out.println(!y); 		//true
		
		boolean b1=10>20;
		System.out.println(b1);   // false
		
		boolean b2 =20>10;
		System.out.println(b2);   // true
		
		System.out.println(b1 && b2);  //false
		System.out.println(b1 || b2);  //true
		
		 System.out.println((10<20) && (20>10));   //true
		 
		 
		
		
	}

}
