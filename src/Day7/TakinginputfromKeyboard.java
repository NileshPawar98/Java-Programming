package Day7;

import java.util.Scanner;

public class TakinginputfromKeyboard {

	public static void main(String[] args) {

		
		Scanner sc = new Scanner(System.in);
	//	System.out.println("Enter the Number: ");
/*		int num = sc.nextInt();
		System.out.println("Given no is: "+num);
	*/	
	/*	double num =sc.nextDouble();
		System.out.println("Given value is: "+num);

*/
		System.out.println("Enter your city: ");
		String city=sc.next();
		System.out.println("Your city is: "+city);

		sc.close();
}

}