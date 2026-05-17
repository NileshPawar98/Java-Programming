package Day4;

public class SwitchCaseExp {

	public static void main(String[] args) {

		int weekNum = 10;
		
		switch(weekNum)
		{
		case 1: System.out.println("Sunday"); break;
		case 2: System.out.println("monday"); break;
		case 3: System.out.println("Tuesday"); break;
		case 4: System.out.println("Wedensday"); break;
		case 5: System.out.println("Thursday"); break;
		case 6: System.out.println("Friday");  break;
		case 7: System.out.println("Saturday"); break;
		default: System.out.println("Invaild week Number");
		} 
		
	}

}
