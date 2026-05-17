package Day6;

public class EvenandOddFromArray {

	public static void main(String[] args) {

		int a[] = {10,20,30,40,50};
		
		for(int i = 0; i<=a.length-1; i++)
		{
			if(a[i]%2==0)
			{
				System.out.println("Even Number: "+a[i]);
			}
			else
			{
				System.out.println("Odd Number: "+a[i]);
			}
		}
	}

}
