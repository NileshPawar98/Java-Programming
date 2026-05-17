package Day16;


interface Shape{		// we are writing what is allowed in interface
	
	int lenght = 10; 		// by default this is final & static Variable
	int width = 20;			//Final & static
	
	void circle();			// this is abstract method
	
	default void square()
	{
		System.out.println("This is square....");   //Normal method is not allowed in interface it should be default or static
		
	}
	static void rectangle()
	{
		System.out.println("This is rectangle...");
	}
	
}
public class InterfaceDemo implements Shape{

	public void circle()
	{
		System.out.println("this is circle - Abstract method");
	}
	
	void traingle()
	{
		System.out.println("This is trangle..");
	}
	
	int x = 100, y=200;
	
	public static void main(String[] args) {
		
		//Scenario - 1
		
		InterfaceDemo ifobj = new InterfaceDemo();
		ifobj.circle();   //abstract method
		ifobj.square();   //Default method
		ifobj.traingle();  
		Shape.rectangle();   // static method can directly access from interface 
		System.out.println(ifobj.x+ifobj.y);
		
		// Scenario - 2
		System.out.println();    //only for line next
		Shape sh = new InterfaceDemo();
		sh.circle();    // abstract
		sh.square();    // default
		
		Shape.rectangle();   // Static method can directly access from interface.
		
		//sh.traingle;   //we cannot access
		
		System.out.println(Shape.lenght * Shape.width);    // Accessing static variables directly
		
		//System.out.println(sh.x+sh.y);   // we cannot access
	}

}
