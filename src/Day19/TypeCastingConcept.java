package Day19;

	//Upcasting - converting value from smaller ----> Larger
	// int---> Long
	// float ---> double

	//Downcasting - Converting value from larger ---> Smaller
	// Long --> int
	// double --> float

public class TypeCastingConcept {

	public static void main(String[] args) {

		// Upcasting - Automatic ---smaller to larger
		int intvalue = 100;
		long longvalue = intvalue;
		System.out.println(longvalue);
		
		float floatvalue=10.5f;
		double doublevalue=floatvalue;
		System.out.println(doublevalue);
		
		//Downcasting --Manually. ---> Larger to smaller.
		
		long longervalue1=10000;
		int intvalue1 = (int)longervalue1;
		System.out.println(intvalue1);
		
		double dvalue= 125.55;
		float fvalue=(float)dvalue;
		System.out.println(fvalue);
		
		//Example - 1
		int i = 100; 
		double d = i;   //Upcasting
		System.out.println(d);
		
		//Example - 2
		double d1 =10.5;
		int i1 =(int)d;  //Downcasting
		System.out.println(i1);
		
		
		
		
		
		
	}

}
