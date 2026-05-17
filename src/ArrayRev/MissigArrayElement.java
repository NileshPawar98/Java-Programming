package ArrayRev;

public class MissigArrayElement {

	public static void main(String[] args) {

		int arr[] = {10,20,30,40,50,70,80,90,100};
		
		int sum1 = 0;
		for(int i = 0; i<=arr.length-1; i++)
		{
			sum1=sum1+arr[i];
		}
		System.out.println("Sum or Array Element: "+sum1);
		
		int sum2 = 0;
		for(int i = 10; i<=100; i +=10 )
		{
			sum2=sum2+i;
		}
		System.out.println("Sum of Range of element in array: "+sum2);
		
		System.out.println("Missing no is: "+(sum2-sum1));
	
	}

}
