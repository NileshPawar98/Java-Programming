package rev2;

public class OperatorsRev {

	public static void main(String[] args) {

		int a = 100, b = 200;
		System.out.println("Arithmetic Operator");
		
		System.out.println("Sum a&b is: "+(a+b));
		System.out.println("Diff a&b is: "+(a-b));
		System.out.println("Multiplication of a&b is:"+(a*b));
		System.out.println("Division of a&b is: "+(a/b));
		System.out.println("Modulo Division of a&b is: "+(a%b));
		
		System.out.println("___________________________________________");
		System.out.println("Relation Operator");
		
		System.out.println(a==b);
		System.out.println(a!=b);
		System.out.println(a>b);
		System.out.println(a<b);
		System.out.println(a>=b);
		System.out.println(a<=b);
		
		System.out.println("___________________________________________");
		System.out.println("Logical Operator");
		
		boolean x = true;
		boolean y = false;
		
		System.out.println(x && y);  //false
		System.out.println(x || y);  //true
		System.out.println(!x);  // //false
		System.out.println(!y);  // true
		
		System.out.println("___________________________________________");
		System.out.println("Assignment Operator");

		int k = 10;
		k+=5; 		// k=k+5;
		System.out.println(k);
		k-=5;   	// k=k-5;
		System.out.println(k);
		k*=2; 		//k=k*2;
		System.out.println(k);
		k/=2;		//k=k/2;
		System.out.println(k);
		k%=2;		//k=k%2;
		System.out.println(k);
		
		System.out.println("___________________________________________");
		System.out.println("Unery operator/Inc,Dec Operator");
	
		int x1 = 10, y1 = 20;
		x1++;		y1--;
		System.out.println(x1+" "+y1);
		--x1;		++y1;
		System.out.println(x1+" "+y1);	
		
		
		
		
		
		
		
	}

}
