package Day18;

public class FinallyBlock {

	public static void main(String[] args) {

		String s = null;

		try 
		{
			System.out.println(s.length());
		} 
		catch (NullPointerException e) 
		{
			System.out.println("Catch Block Handled Exception....");
			System.out.println(e.getMessage());
		}
		finally 
		{
			System.out.println("you entered into finally Block...");
		}

		System.out.println("Program Finished.....");
	}

}
