package Day7;

public class SearchingElementInArray2 {

	public static void main(String[] args) {

		//Liner Search  By using enhanced for loop
		int a[] = {10,20,30,40,50};
		int search_element=30;
		
		boolean status = false;   	// false - not found     true - found
		
		for(int x:a)
		{
			if(x==search_element)
			{
				System.out.println("Element found");
				status=true;
				break;
			}
		}
		if(status==false)
		{
			System.out.println("Element not found");
		}
	}

}
