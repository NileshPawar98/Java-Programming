package Day13;

public class StaticMain {

	public static void main(String[] args) {

		System.out.println(StaticDemo.a);   // if you separate main method in another class you need to add class name in front of class method to access that
		StaticDemo.m1();
		
	//	System.out.println(b);   // Cannot access, b is non-static
	//	m2();
		
		
		StaticDemo sd = new StaticDemo();
		System.out.println(sd.b);
		sd.m2();
		sd.m();
				
	}
}
