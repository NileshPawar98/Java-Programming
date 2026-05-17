package Day15;

class Test 
{
	final int x = 100;
}

public class FinalKeyword {

	public static void main(String[] args) {

		Test t = new Test();

	//	t.x = 200;		// Incorrect, bcz x is final variables we cannot change the value of the X 

		System.out.println(t.x);
	}

}
