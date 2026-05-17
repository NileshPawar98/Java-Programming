package Day2;

public class DataTypesDemo {

	public static void main(String[] args) {

		// Numeric Data types.
		int a = 100, b = 200;
		System.out.println("The Value of a is: " + a);
		System.out.println("The Value of b is: " + b);
		System.out.println(a + b);

		System.out.println("The Value of a&b is: " + (a + b));

		byte by = 125;
		System.out.println(by);

		short sh = 3535;
		System.out.println(sh);

		long l = 1234567890L;			// literal is needed L/l
		System.out.println(l);
		
		//Decimal numbers - float, double
		
		float item_price=15.5F;
		System.out.println(item_price);   // literal is needed F/f
		
		
		double dbl = 1234.4342153;
		System.out.println(dbl);
		
		
		char grade='A';
		System.out.println(grade);
		
		String name= "john";
		System.out.println(name);
		

	}

}
