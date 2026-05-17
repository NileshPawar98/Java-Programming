package Day9;

public class Assign2RemoveJunkfromString {

	public static void main(String[] args) {

		//Remove Junk and special character from String.
		
		String s = "hi!@#$ %^@&* tau %$ ganu ^^%$Pawar # 23562452 ";
		s=s.replaceAll("[^a-zA-Z0-9]", "");
		System.out.println(s);
		
		
	}

}
