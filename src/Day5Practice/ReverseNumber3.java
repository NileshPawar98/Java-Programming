package Day5Practice;

import java.util.Scanner;

public class ReverseNumber3 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number: ");
		int num = sc.nextInt();

		StringBuilder sbl = new StringBuilder();
		sbl.append(num);

		StringBuilder rev = sbl.reverse();
		System.out.println("Reversed Number is: " + rev);
		sc.close();

	}

}
