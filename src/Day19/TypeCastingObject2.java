package Day19;

	//cat ct= (cat) an;
	// A  B    C	D




class Animal{}

class Dog extends Animal{}
class cat extends Animal{}






public class TypeCastingObject2 {

	public static void main(String[] args) {

		//Rule - 1 Conversion is valid or not
		//The type of 'd' and 'c' must have some relationship (either parent to child or child to parent 
		
		//Animal an = new Dog();
		//cat ct= (cat) an;
		
		//Animal an = new Dog();
		// cat ct = (cat) an;    // Valid as per rule 1
		
		//Dog dg = new Dog();
		//Cat ct = (Cat) dg;   // Invalid as per Rule 1
		
		// Rule 2 : Assignment is valid or not
		// 'C' Must be either same or child of 'A'
		
		//Animal an = new Dog();
		//cat ct = (cat) an;  //Vaild as per Rule2
		
		//Animal an = new Dog();
		//Cat ct = (Dog) an;   //Invalid as per Rule2
  		
		// Rule 3 - The Underlying Object type of 'd' must be either same or child of 'c'
		
		//Animal an = new Dog();
		//cat ct = (cat) an;    // Invalid as per Rule 3
		
		
		//Rule 1, Rule2 Rule3
		Animal an = new Dog();
		Dog dg = (Dog) an;		// Rule1 - yes, Rule2 - yes
		
		
		
		
		
		
		
		
	}

}
