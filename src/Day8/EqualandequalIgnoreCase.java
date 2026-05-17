package Day8;

public class EqualandequalIgnoreCase {

	public static void main(String[] args) {


		String s1 = "Welcome";
		String s2 = "Welcome";
		
		System.out.println(s1==s2);  //true
		System.out.println(s1.equals(s2));  //true
		System.out.println(s1.equals("Welcome"));
		System.out.println(s1.equalsIgnoreCase("welcome"));
		
	}

}
