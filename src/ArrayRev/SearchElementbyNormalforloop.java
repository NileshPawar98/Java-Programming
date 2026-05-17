package ArrayRev;

public class SearchElementbyNormalforloop {

	public static void main(String[] args) {

		int arr[] = {10,20,30,40,50};
		
		int no = 30;
		for(int i = 0; i<arr.length; i++)
		{
			if(arr[i]==no) {
				System.out.println("Element Found: "+arr[i]);
				break;
			}
		}
		
		
		
		
		
		
	}

}
