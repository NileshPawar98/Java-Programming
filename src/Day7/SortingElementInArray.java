package Day7;

import java.util.Arrays;

public class SortingElementInArray {

	public static void main(String[] args) {

		int a[] = {100,600,200,400,500};
		
		System.out.println("Before sorting Array: ");
		
		System.out.println(Arrays.toString(a));   // Printing Arrays using built in method
		
		/*for(int value:a)
			System.out.println(value);
		*/
		
		
		Arrays.sort(a);  // Sort elements in array
		
		System.out.println("After sorting: ");
		System.out.println(Arrays.toString(a));
	}

}
