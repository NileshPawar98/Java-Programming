package Day13;

public class StaticDemo {

	
	static int a = 10;
	int b = 20; // non-static variable

	static void m1() // static
	{
		System.out.println("this is m1 static method...");
	}

	void m2() // Non - static method
	{
		System.out.println("this is non-static method");
	}
	
	void m()			// non-static method
	{
		System.out.println(a);
		System.out.println(b);
		m1();
		m2();
		
	}
/*
	public static void main(String[] args) {

		System.out.println(a);
		m1();
		
	//	System.out.println(b);   // Cannot access, b is non-static
	//	m2();
		
		
		StaticDemo sd = new StaticDemo();
		System.out.println(sd.b);
		sd.m2();
		sd.m();
				
	}	*/
	

}
