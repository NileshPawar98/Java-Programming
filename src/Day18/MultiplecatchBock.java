package Day18;

public class MultiplecatchBock {

	public static void main(String[] args) {
		
		System.out.println("Program is started...");
		
		String s =null;
		
		try 
		{
		System.out.println(s.length());
		 }
	/*	catch(ArithmeticException e)
		{
			System.out.println("Handled Exception....");
			System.out.println(e.getMessage());
		}
		catch(NullPointerException e)
		{
			System.out.println("Handled Exception....");
			System.out.println(e.getMessage());
		}
		catch(NumberFormatException e)
		{
			System.out.println("Handled Exception....");
			System.out.println(e.getMessage());
		}
	*/
		catch(Exception e)  // This Catch block can handle any type of exception in Java
		{
			System.out.println("Handled Exception....");
			System.out.println(e.getMessage());
		}
		
		System.out.println("Program finished....");
		
		
	}
	
}
