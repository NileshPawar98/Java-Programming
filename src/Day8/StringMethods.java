package Day8;

public class StringMethods {

	public static void main(String[] args) {

		String s ="Welcome";
		//String a = new String("Welcome");
		//System.out.println(s);
		
		int res = s.length();  // - returns length of String (number of characters)
		System.out.println(res);  //7  - Below all are the way to print length of String 
		System.out.println(s.length());  //7
		System.out.println("Welcome".length()); //7
		
		
		
		// Concat() - Joining Strings.
		String s1="Welcome ";
		String s2 = "to Java ";
		String s3 = "Automation";
		
		System.out.println(s1+s2);  // Welcome to Java
		System.out.println(s1.concat(s2));  // Welcome to Java
		
		System.out.println(s1+s2+s3); // Welcome to java Automation
		System.out.println(s1.concat(s2).concat(s3)); // Welcome to java Automation
		System.out.println(s1.concat(s2+s3)); // Welcome to java Automation
		
		System.out.println("Welcome"+" to Java");  // Welcome to Java
		System.out.println("Welcome".concat(" to Java"));  // Welcome to Java
		
		//trim() - Remove the spaces from right and left side
		s="   Welcome   ";
		System.out.println(s);
		System.out.println("Before triming: " +s.length());
		
		System.out.println(s.trim());
		System.out.println("After triming: "+s.trim().length());
		
		
		//chatAt() - return a character from a string based on index
		//Index will start from 0
		s="Welcome";
		System.out.println(s.charAt(3));
		System.out.println(s.charAt(0));
		
		//Contains() - Basically check whether this is part of Main string or not        -true/false
		// it is always returns boolean value
		
		System.out.println(s.contains("Wel"));//true
		System.out.println(s.contains("come")); // true
		System.out.println(s.contains("wel")); // false
		System.out.println(s.contains("COME"));// false
		System.out.println(s.concat("welme"));  //false
		
		
	}

}
