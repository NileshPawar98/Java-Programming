package Day11;

public class ConstructorDemo {

	int x,y;
	
	ConstructorDemo()  //Default Constructor
	{
		x=100;
		y=200;
		
	}
/*	ConstructorDemo(int a, int b)  //Parameterized construtor
	{
		x=a;
		y=b;
		
	}
	*/
	void sum()
	{
		System.out.println(x+y);
	}
	
	
	public static void main(String[] args) {

		ConstructorDemo cd = new ConstructorDemo(); // Invoke Default Constructor
		//ConstructorDemo cd = new ConstructorDemo(10,20);  //Parameterized Constructor
		
		cd.sum();
		
	}

}
