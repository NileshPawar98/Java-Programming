package rev2;

import java.util.Scanner;

public class ArithmeticDemo {

	public static void main(String[] args) {

		System.out.println("Enter your marks: ");

		Scanner sc = new Scanner(System.in);

		int English = sc.nextInt();
		int Marathi = sc.nextInt();
		int Hindi = sc.nextInt();

		int sum = English + Marathi + Hindi;
		System.out.println("Total Marks is: " + sum);
		int ave = sum / 3;

		System.out.println("Average Marks is: "+ave);
		if(ave>200)
		{
			System.out.println("You are passed");
		}else if (ave<200)
		{
			System.out.println("You are failed");
		}
		else
		{
			System.out.println("Invalid Input");
		}
		sc.close();
		

	}

}
