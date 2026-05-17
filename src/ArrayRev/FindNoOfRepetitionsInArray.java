package ArrayRev;

public class FindNoOfRepetitionsInArray {

	public static void main(String[] args) {

		int arr[] = {10,20,20,30,40,40,50,10};
		
		int no = 50;
		int count = 0;
		
		for(int i = 0; i<arr.length; i++)
		{
			if(no==arr[i])
			{
				count++;
			}
		}
		System.out.println("Element "+no+" is Repeated "+count+" times");
	}

}
