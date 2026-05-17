package Day5Practice;

import java.util.Scanner;

public class ReverseNumber {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a Number: ");
		
		int num = sc.nextInt();
		
		//1. using algorithm
		
		int rev =0;
		
		while(num!=0)
		{
			rev=rev*10 + num%10;   //0+1234%10=4   40+3=43    430+2=432   4320+1=4321     By using % operator last digit will store in num variable 
			num=num/10;  // 12345/1123    123/10=12   12/10= 1  1/10=0  -- By using / operator will eliminate last digit in every iteration
		}
		
		System.out.println("Reverse Number is: "+rev);
		
		
		sc.close();
	}
}
