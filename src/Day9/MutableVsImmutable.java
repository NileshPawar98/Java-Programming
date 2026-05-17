package Day9;

import java.util.Arrays;

public class MutableVsImmutable {

	public static void main(String[] args) {

		int a[] = {20,10,40,50,30,};
		
		//Mutable - Can change
		System.out.println(Arrays.toString(a));
		Arrays.sort(a);  //Mutable bcz arrays got change
		System.out.println(Arrays.toString(a));
		
		//Immutable
		String s=new String("Welcome");
		
		System.out.println(s);  // Welcome
		String concat = s.concat(" to Java");  // We have created one another String variable to Concat the String that is why String is Immutable we can not change original  Value.
		System.out.println(concat);   // Welcome ----> Immutable We can not change the Value
		
	
		
		
	}

}
