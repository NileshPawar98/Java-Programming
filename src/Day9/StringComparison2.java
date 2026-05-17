package Day9;

public class StringComparison2 {

	public static void main(String[] args) {
		
		// case3
		String s1 = "abc";  //false
		String s2 = new String("abc"); //true
		
		System.out.println(s1==s2);
		System.out.println(s1.equals(s2));
		
		//Case4
		String s3="abc";
		String s4=new String("abc");
		String s5=s4;
		
		System.out.println(s3==s4); //false
		System.out.println(s3.equals(s4));  //true
		
		System.out.println(s4==s5); //true  //Objects are same/equals
		System.out.println(s3.equals(s4));  //true
		
		System.out.println(s3==s5);  //false
		System.out.println(s3.equals(s5));  //true
		
		
		
		
		
		
		
		
	}

}
