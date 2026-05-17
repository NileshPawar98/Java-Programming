package Day9;

public class StringComparison {

	public static void main(String[] args) {

/*		// Case1
		String s1 = "Welcome";
		String s2 = "Welcome";
		
		System.out.println(s1==s2);  // true
		System.out.println(s1.equals(s2));  //true
	
		
*/		
		//case2
		String s1 = new String("Welcome");
		String s2 = new String("Welcome");
		System.out.println(s1);
		System.out.println(s2);
		
		System.out.println(s1==s2);  // false  -- to compare the objects
		System.out.println(s1.equals(s2));  // true - - to compare values of objects
		
		
		
	}

}
