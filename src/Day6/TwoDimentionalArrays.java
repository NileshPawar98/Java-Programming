package Day6;

/*
1) Declar An Array
2) Add Value into array
3) Find size of an array
4) read single value from an array
5) read multiple vales from an array
*/

public class TwoDimentionalArrays {

	public static void main(String[] args) {

		//1) Declaring An Array
		
		//Approach - 1
		
	//	int [][]a = new int[3][2];   // all ways are correct to declare array
	//	int []a[] = new int[3][2];
	//	int a[][] = new int[3][2];
		
		//2) Add Value into array
/*		a[0][0] = 100;
		a[0][1] = 200;
		
		a[1][0] = 300;
		a[1][1] = 400;
		
		a[2][0] = 500;
		a[2][1] = 600;
	*/	
		
		
		//Approach - 2
		
		int b [][] = { 
				{100,200},
				{300,400},
				{500,600} 
				};                          
		
		
		//Find size of an array
		System.out.println("Lenght of rows: "+b.length);
		System.out.println("Lenght of colums: "+b[0].length);
		
		//4) read single value from an array
		System.out.println(b[2][1]);
		
		//Read multiple/All vales from an Array
		for(int r=0;r<=b.length-1;r++)
		{
			for(int c=0; c<=b[r].length-1; c++)
			{
				System.out.print(b[r][c]+"  ");
			}
			System.out.println();
		}
	}

}
