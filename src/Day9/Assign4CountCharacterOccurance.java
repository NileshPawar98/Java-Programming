package Day9;

public class Assign4CountCharacterOccurance {

	public static void main(String[] args) {

		String s = "Java Programming Java Oops";

		int totalcount = s.length(); // total len
		int totalcount_afterRemove = s.replace("a", "").length(); // total len after Removing a
		int count = totalcount - totalcount_afterRemove;
		System.out.println("Number occurance of a is: " + count);

	}

}
