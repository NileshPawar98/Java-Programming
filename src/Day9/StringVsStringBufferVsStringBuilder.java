package Day9;

public class StringVsStringBufferVsStringBuilder {

	public static void main(String[] args) {

		//String - Immutable
		String s="Welcome";
		s.concat(" to Java");
		System.out.println(s);   // immutable, Cannot Change original Value of s
		
		//StringBuffer - mutable
		StringBuffer J = new StringBuffer("Welcome");
		J.append(" to Java");
		System.out.println(J);   // Mutable we can change original value of J
		
		// StringBuilder - Mutable
		StringBuilder sb= new StringBuilder("Welcome");
		sb.append(" to java");
		System.out.println(sb);  // Welcome to Java  mutable, we can change original Value of sb
		
	
		
		
		
	}

}
