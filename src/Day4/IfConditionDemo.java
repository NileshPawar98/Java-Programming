package Day4;

import java.util.Scanner;

public class IfConditionDemo {

	public static void main(String[] args) {

		Scanner sc= new Scanner(System.in);
		
		System.out.println("Enter Your age: ");
		
		int person_age = sc.nextInt();
		 
		if(person_age >=15) {
			System.out.println("Eligible for vote");
		}
		
		sc.close();
	}

}
