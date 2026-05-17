package Day15;

class ABC
{
	void m1(int a)
	{
		System.out.println(a);
	}
	
	void m2(int b)
	{
		System.out.println(b);
	}
}

class XYZ extends ABC
{
	void m1(int a) 					// Overriding - We are changing Implementation not declaration
	{
		System.out.println(a*a);
	}
	void m2(int b)					// Overriding // Common point in overloading and Overriding method name is same.  
	{
		System.out.println(b*b);		
	}
	
	void m2(int a, int b)			// Overloading - We are changing Declaration so this is Overloading 
	{
		System.out.println(a+b);
	}
}
//Overriding we can not achive without Inheritance.
//Overloading we can achive with or without Inheritance.
//Overloading is Inheritance concept
//Overriding is Polymorphism concept 


public class OverloadingVsOeverriding {

	public static void main(String[] args) {

		
		XYZ xyz = new XYZ();
		xyz.m1(10);
		xyz.m2(20);
		xyz.m2(10, 20);
	}

}
