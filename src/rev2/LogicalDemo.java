package rev2;

public class LogicalDemo {

	public static void main(String[] args) {

		boolean isLoggedin = true;
		boolean isAdmin = false;
		
		if(isLoggedin && isAdmin)
		{
			System.out.println("Admin Access Granted");
		}
		else if(isLoggedin || !isAdmin)
		{
			System.out.println("User access Granted");
		}
		else
		{
			System.out.println("Access Denied");
		}
	}

}
