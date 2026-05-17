package Day4;

import java.util.Scanner;

public class IfElseConditionDemo {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter Your age: ");

		int person_age = sc.nextInt();

		if (person_age >= 15) {
			System.out.println("Eligible for vote");
		} else {
			System.out.println("Not Eligible for vote");
		}
		
		sc.close();
	}

}
