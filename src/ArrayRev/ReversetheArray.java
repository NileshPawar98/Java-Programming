package ArrayRev;

public class ReversetheArray {

	public static void main(String[] args) {

		int arr[] = {10, 20, 30, 40, 50};

	/*	System.out.println("Orignal Array: ");
		for (int i = 0; i < arr.length; i++) {
			System.out.print(arr[i] + " ");
		}
		System.out.println();
		System.out.println("Reversed Array");
		for (int i = arr.length - 1; i >= 0; i--) {
			System.out.print(arr[i] + " ");
		}
		
		*/
		
		System.out.println("Orignal Array is: ");
		for(int i = 0; i<arr.length; i++)
		{
			System.out.print(arr[i]+" ");
		}
		System.out.println();
		System.out.println("Reverse Array is: ");
		for(int i = arr.length-1; i>=0; i--)
		{
			System.out.print(arr[i]+" ");
		}
	}

}
