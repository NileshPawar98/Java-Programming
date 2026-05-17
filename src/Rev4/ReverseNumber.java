package Rev4;

import java.util.Scanner;

public class ReverseNumber {

	public static void main(String[] args) {

		System.out.println("Enter Number: ");
		
		Scanner sc = new Scanner(System.in);
		int num = sc.nextInt();
		
		int rev = 0;
		
		do {
			rev = rev*10 + num%10;
			num = num/10;
			
		}while(num!=0);
		
		
		System.out.println(rev);
		sc.close();
	}

}
