package Day19;

public class TypeCastingObjects3 {

	public static void main(String[] args) {

		//Ex1
		//Object o = new String("Welcome");
		//StringBuffer sb = (StringBuffer) o;   //Rule1 - yes, Rule2 - Yes, Rule3 - failed
		
		//Ex2
		//String s =  new String("Welcome");
		//StringBuffer sb = (StringBuffer) s;  //Rule1 - failed
		
		//Ex3
		//Object o = new String("Welcome");
		//StringBuffer sb = (StringBuffer) o;  //Rule1 - Yes, Rule2 - Yes, Rule3- Failed
		
		//Ex4:
		//Object  o = new String ("Welcome");
		//StringBuffer sb =(String) o;  //Rule1 - Passed, Rule2- Failed;
		
		//Ex5:
		//String s = new String("Welcome");
		//StringBuffer sb=(String) s;   //Rule1-Passed, Rule2- Failed
		
		//Ex6
		//Object o = new String("Welcome");
		//StringBuffer sb= (StringBuffer) 0;  //Rule1- Passed, Rule3 - Passed, Rule3- Failed
		
		//Ex7
		Object O = new String("Welcome");
		String s = (String) O;		//Rule1 - Passed, Rule2 - Passed,  Rule3 - Passed.
		
		System.out.println(s);
		
		
		
		
		
		
	}

}
