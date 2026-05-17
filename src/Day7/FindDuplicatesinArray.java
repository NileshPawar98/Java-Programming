package Day7;

public class FindDuplicatesinArray {

	public static void main(String[] args) {

		//Find duplicates in array By using enhanced loop
		int a[] = {100,200,100,300,100,400,100};
		int num=100;
		int count=0;
		
	/*	for(int value:a)
		{
			if(value==num)
			{
				count++;
			}
		}
		System.out.println(count);
	*/	
		
		
		for(int i =0; i<=a.length-1; i++)
		{
			if(num==a[i])
				count++;
				
		}
		System.out.println(count);
	}

}
