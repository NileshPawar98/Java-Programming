package Day5;

public class whileloopEvenOrOddNumber {

	public static void main(String[] args) {

		// While Loop Examples
		
		int i = 1;

		while (i <= 10) 
		{
			if (i % 2 == 0) {
				System.out.println(i + " Even");
			} else {
				System.out.println(i + " Odd");
			}
			i++;
		}

		// Exp 4 - print 10...1 number
		int a = 10;

		while (a >= 0) 
		{
			System.out.println(a);
			a--;
		}

	}

}
