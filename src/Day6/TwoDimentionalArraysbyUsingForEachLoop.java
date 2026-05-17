package Day6;

public class TwoDimentionalArraysbyUsingForEachLoop {

	public static void main(String[] args) {

		
		
		int a[][] = new int[3][2];
		
		//2) Add Value into array
		a[0][0] = 100;
		a[0][1] = 200;
		
		a[1][0] = 300;
		a[1][1] = 400;
		
		a[2][0] = 500;
		a[2][1] = 600;
		// Enhanced loop/for each loop
		
		for(int arr[]:a)
		{
			for(int x:arr)
			{
				System.out.print(x+" ");
			}
			System.out.println();
		}
	}

}
