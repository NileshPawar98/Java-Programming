package Rev1;

public class TypeCasting {

	public static void main(String args[]) {
		
		//Implicit Type casting
		int a = 20;
		double b=a;
		
		System.out.println("New value of b is:" +b);
		
		//Explicit type casting
		double d = 10.5;
		int t = (int) d;
		
		System.out.println("New value of t is:"+ t);
	}
}
