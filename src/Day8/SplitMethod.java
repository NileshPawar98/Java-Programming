package Day8;

import java.util.Arrays;

public class SplitMethod {

	public static void main(String[] args) {

		//Ex1
		String s = "abc@gmail.com";
		
		String a[]=s.split("@");
		System.out.println(a[0]);
		System.out.println(a[1]);
		
		System.out.println(Arrays.toString(a));
		
		//ex2
		String Amount = "$15,20,55";  //exp 152055
		System.out.println(Amount.replace("$", "").replace(",", ""));
		
		//ex3
		s="abc,123@xyz";
		String arr1[]=s.split(",");
		System.out.println(Arrays.toString(arr1));  //[abc, 123@xyz]
		
		String arr2[]=arr1[1].split("@");
		System.out.println(Arrays.toString(arr2));  //[123, xyz]
		
		System.out.println(arr1[0]);
		System.out.println(arr2[0]);
		System.out.println(arr2[1]);
		
		//ex4
		s="abc 123 zyz";
		String ar[]=s.split(" ");
		System.out.println(Arrays.toString(ar));
		
		//ex5
		String name= "John Kenedy";
		System.out.println(name.replace('J', 'j').contains("john"));
		System.out.println(name.toLowerCase().contains("john"));
		
		
		
		
	}

}
