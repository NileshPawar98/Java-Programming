package Day4;

public class LargestOf3Number {

	public static void main(String[] args) {

		int a = 100, b = 200, c = 300;

		if (a > b && a > c) {
			System.out.println("A is largest: "+a);
		}  
		else if (b > a && b > c) {
			System.out.println("B is largest: "+b);
		} 
		else {
			System.out.println("C is largest: "+c);
		}

	}

}
