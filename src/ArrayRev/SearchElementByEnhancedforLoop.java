package ArrayRev;

public class SearchElementByEnhancedforLoop {

	public static void main(String[] args) {

		int arr[] = {10,20,30,40,40,50};
		
		int no = 20;
		int count = 0;
		
		for(int x:arr)	
		{
			if(x==no) {
			System.out.println("Element found: "+x);
			count++;
			break;
			}
			
		}
		if(count ==0)
			System.out.println("Element not found: ");
	}

}
