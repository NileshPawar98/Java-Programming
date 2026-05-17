package Day7;

public class SearchingElementInArray {

	public static void main(String[] args) {

		//Liner Search    by using normal for loop
		int a[] = {10,20,30,40,50};
		int search_element=300;
		
		boolean status = false;   	// false - not found     true - found
		for(int i =0; i<=a.length-1; i++)
		{
			if(a[i]==search_element)
			{
				System.out.println("Element Found");
				status = true;
				break;
			}
		}
		if(status==false)
		{
			System.out.println("Element not found");
		}
		
	}

}
