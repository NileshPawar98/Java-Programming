package Day17;

public class DataConversionMethods {

	public static void main(String[] args) {
		
		// String --> int
		
		// String s = "Welcome";  //cannot convert to int
		
		String s1 = "10";
		String s2 = "20";
		System.out.println(Integer.parseInt(s1)+Integer.parseInt(s2));
		
		System.out.println();
		//String --> double
		String a1 = "10.5";
		String a2 = "20.5";
		
		System.out.println(Double.parseDouble(a1)+Double.parseDouble(a2));
		
		//String to boolean
		String d = "selenium";   // other then true, If you pass any sting that will return false.
		System.out.println(Boolean.parseBoolean(d));
		
		// int, double, boolean, char-----> String
		int a =10;
		double f = 10.5;
		char c = 'A';
		boolean bool = true;
		
		String s3=String.valueOf(a);
		System.out.println(s3);
		
		s3 = String.valueOf(f);
		System.out.println(s3);
		
		s3 = String.valueOf(c);
		System.out.println(s3);
		
		s3 = String.valueOf(bool);
		System.out.println(s3);
	}
}
