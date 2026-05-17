package Day6;

public class ObjectArray {

	public static void main(String[] args) {

		Object a[] = {100, 10.5, 'A', "Welcome", true};
		
		//Approach - 1   - by using Enhanced for loop/ for each loop
		for(Object x :a)
		{
			System.out.println(x);
		}
		
		
		//Approach - 2		- by Using Normal for Loop
		for(int i =0; i<a.length; i++)
		{
			System.out.println(a[i]);
		}
	}

}
