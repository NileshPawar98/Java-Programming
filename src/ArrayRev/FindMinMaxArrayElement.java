package ArrayRev;

public class FindMinMaxArrayElement {

	public static void main(String[] args) {

		int arr[] = {10,25,3,47,19,8};
		
		int max = arr[0];
		int min = arr[0];
		
		for(int i = 0; i<=arr.length-1; i++) {
			if (arr[i] > max)
			{
				max=arr[i];
			}
			
			if (arr[i] < max)
			{
				min=arr[i];
			}
			
		}
		System.out.println("Maximum Number is: "+max);
		System.out.println("Minimum Number is: "+min);
	}

}
