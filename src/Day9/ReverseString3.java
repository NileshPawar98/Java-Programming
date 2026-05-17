package Day9;

public class ReverseString3 {

	public static void main(String[] args) {


		
		String s = "Welcome";
		String rev = "";

		char a[] = s.toCharArray();

		for (int i = a.length - 1; i >= 0; i--) {
			rev = rev + a[i];
		}
		System.out.println("Reverse String is: " + rev);

	}

}
