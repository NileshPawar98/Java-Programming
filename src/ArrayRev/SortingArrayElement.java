package ArrayRev;

import java.util.Arrays;

public class SortingArrayElement {

	public static void main(String[] args) {

		int arr[] = {70,45,35,40,50,60,101,01};
		System.out.println("Before Sorting: ");
		System.out.println(Arrays.toString(arr));
		
		Arrays.sort(arr);
		
		System.out.println("After Sorting: ");
		System.out.println(Arrays.toString(arr));
	}

}
