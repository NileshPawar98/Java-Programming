package Rev4;

import java.util.Scanner;

public class UserInputEvenNo {

	public static void main(String[] args) {

		System.out.println("Enter an Amount: ");
		
		Scanner sc = new Scanner(System.in);
		int input = sc.nextInt();
		int count = 0;
		int i = 1;
		
		while(i<=input)
		{
			if(i%2==0)
			{
				System.out.println(i);   
				count++;
			}
			i++;
			
		}
		System.out.println("Total Even Number: " + count);
		
		sc.close();
	}

}
