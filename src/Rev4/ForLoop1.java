package Rev4;

public class ForLoop1 {

	public static void main(String[] args) {

		int count = 0;
		//int amount = 100;
		
		for (int i = 0; i<=100; i++)
		{
			if(i%2==0) {
				count++;
			}
			
		}
		System.out.println("Total even number between 1 to 100 is: "+count);
		
	}

}
