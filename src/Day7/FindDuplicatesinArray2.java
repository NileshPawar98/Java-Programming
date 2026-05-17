package Day7;

public class FindDuplicatesinArray2 {

	public static void main(String[] args) {

		//Find duplicates in array By using Normal for loop
		int a[] = {100,200,100,300,100,400,100};
		int num=100;
		int count=0;
		
		for(int i =0; i<=a.length-1; i++)
		{
			if(num==a[i])
				count++;
				
		}
		System.out.println(count);
	}

}
