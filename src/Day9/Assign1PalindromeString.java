package Day9;

import java.util.Scanner;

public class Assign1PalindromeString {

	public static void main(String[] args) {

		//reverse String and check palindrome or not
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter you String: ");
		String str = sc.next();
		String org_str=str;
		
		String rev= "";
		
		int len = str.length();
		for(int i= len-1; i>=0;i--)
		{
			rev=rev+str.charAt(i);
		}

		if(org_str.equals(rev))
		{
			System.out.println(org_str+" is Palindrome String");
			
		}else
		{
			System.out.println(org_str+" is not Palindrome String");
		}
		sc.close();
		
		
	}

}
