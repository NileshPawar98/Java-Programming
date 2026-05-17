package Day7;

import java.util.Scanner;

public class TakingMultipleInputfromKeyBorad {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		
/*		System.out.println("Enter first Number: ");
		int num1 = sc.nextInt();
		
		System.out.println("Enter Second Number: ");
		int num2 = sc.nextInt();
		
		System.out.println("Addition of 2 number: "+(num1+num2));

	*/
		System.out.println("Enter Name: ");
		String name=sc.next();
		System.out.println("Your Name is: "+name);
		
		System.out.println("Enter your age: ");
		int age=sc.nextInt();
		System.out.println("Your Age is: "+age);
		
		System.out.println("Enter unknown Value: ");
		Object value=sc.next();
		System.out.println(value);
		
		sc.close();
	}

}
