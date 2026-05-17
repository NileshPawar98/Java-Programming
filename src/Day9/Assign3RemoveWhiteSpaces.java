package Day9;

public class Assign3RemoveWhiteSpaces {

	public static void main(String[] args) {

		String str = "Java programming   selenium    automation ";
		
		System.out.println("Before removeing white spaces: "+str);
		str=str.replaceAll("\\s", "");
		System.out.println("After removing white spaces: "+str);
		
	}

}
