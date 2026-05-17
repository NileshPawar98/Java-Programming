package Day19;

class Parent
{
	String name = "john";
	
	void m1() {
		System.out.println("This is m1 from Parent..");
	}
}
class child extends  Parent{
	int id = 101;
	
	void m2() {
		System.out.println("This is m2 from Child ....");
	}
	
}



public class TypeCastingObjects1 {

	public static void main(String[] args) {

		child c = new child();
		System.out.println(c.name);
		c.m1();
		System.out.println(c.id);
		c.m2();
		
		Parent p = new child();		//Upcasting
		System.out.println(p.name);  //Parent
		p.m1();  //Parent
		
	//	System.out.println(p.id);  // we cannot access
	//	p.m2();  // we cannot access
		 
		
		// Downcasting 
		Parent p1 = new Parent();
		child c1 = (child)p1;
		 
		System.out.println(c1.name);
		System.out.println(c1.id);
		c.m1();
		c.m2();
		
		
		
		
		
		
		
		
		
	}

}
