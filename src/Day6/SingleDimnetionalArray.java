package Day6;
/*
 * 1) Declare An Array
2) Add Value into array
3) Find size of an array
4) read single value from an array
5) read multiple vales from an array
 */

public class SingleDimnetionalArray {

	public static void main(String[] args) {
		
		//1) Declare An Array
		
		//Approach 1
/*		int a[] = new int[5];		//int []a = new int[5];
		a[0]=100;
		a[1]=200;
		a[2]=300;
		a[3]=400;
		a[4]=500;
		a[5]=600;
	*/	
		// Approach 2
		int b[]= {100,200,300,400,500,600};
		
		// find length of Array.
		System.out.println("Lenght of An Array: " +b.length);
		
		//4) read single value from an array
		System.out.println(b[4]);
		
		//5) read multiple vales from an array
		//NOrmal for Loop
		for(int i =0; i<b.length; i++)  //i<=5   i<5  i<=a.lenght-1   i<a.lenght
		{
			System.out.println(b[i]);
		}
		
	}

}
