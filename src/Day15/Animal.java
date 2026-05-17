package Day15;
	
public class Animal {					// Super keyword Example code
	
	String color = "White";
	
	void eat()
	{
		System.out.println("Eating...");
	}
	
}
	
	class Dog extends Animal
	{
		String color = "Black";
		
		void displaycolor()
		{
			System.out.println(super.color);
		}
		void eat()
		{
			//System.out.println("Eating bread...");
			super.eat();
		}
		
	}




