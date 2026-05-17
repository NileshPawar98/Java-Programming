package Day12;

public class OverloadingmainMethods {
	
	void main(int x)
	{
		System.out.println(x);
	}
	void main(String s)
	{
		System.out.println(s);
	}
	void main(String s1, String s2)
	{
		System.out.println(s1+s2);
	}

	
	public static void main(String[] args) {

		OverloadingmainMethods ov = new OverloadingmainMethods();
		ov.main(100);
		ov.main("John");
		ov.main("Hello", "John");
		
		
	}

}
