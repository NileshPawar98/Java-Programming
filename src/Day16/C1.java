package Day16;

public class C1 extends C2 implements I1, I2 {
	
	public void m1()
	{
		System.out.println("Method from I1: " +x);
	}
	public void m2()
	{
		System.out.println("Method from I2: "+y);
	}

	public static void main(String[] args) {

		C1 c1obj = new C1();
		c1obj.m1();
		c1obj.m2();
		c1obj.m3();
		
	}

}
