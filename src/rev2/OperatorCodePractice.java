package rev2;

import java.util.Scanner;

public class OperatorCodePractice {

	public static void main(String[] args) {

		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter you age: ");
		
		int age = sc.nextInt();
		
		if(age>=18)
		{
			System.out.println("Eligible for Vote");
		}else
		{
		System.out.println("Not Eligible for vote");	
		}
		
		sc.close();
		
	}

}
