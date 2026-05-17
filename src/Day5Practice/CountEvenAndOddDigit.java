package Day5Practice;

public class CountEvenAndOddDigit {

	public static void main(String[] args) {

		int num = 123456;
		
		int Even_count = 0;
		int Odd_count = 0;
		
		while(num>0)
		{
			int rem=num%10;
			if(rem%2==0)
			{
				Even_count++;
			}
			else
			{
				Odd_count++;
			}
			num=num/10;
			
		}
		System.out.println("Even Count: "+Even_count);
		System.out.println("Odd Count: "+Odd_count);
		
	}

}
