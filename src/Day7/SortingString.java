package Day7;

import java.util.Arrays;

public class SortingString {

	public static void main(String[] args) {
		
		//Sorting Arrays by using built in method
		//char s[] = {'A', 'C', 'B', 'A'};
		
		String s[] = {"Scott", "Marry", "John", "David"};
		
		System.out.println("Before sorting..."+Arrays.toString(s));
		Arrays.sort(s);
		System.out.println("After Sorting: "+Arrays.toString(s));
	}

}
