package Rev4;

import java.util.Scanner;


//take a number from the user and print its multiplication table up to 10 using a for loop.
public class Forloop2 {

	public static void main(String[] args) {

		System.out.println("Enter number: ");
		Scanner sc = new Scanner(System.in);
		
		int num = sc.nextInt();
		int res = 0;
		
		for(int i = 1; i<=10; i++)
		{
			res = (num*i);
			System.out.println(num + " * " + i + " = " +res);
		}
		
		
		
		
		sc.close();
	}

}
