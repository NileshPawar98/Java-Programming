package Day3;

public class IncrementOperator {

	public static void main(String[] args) {

		// ++ is called increment Operator
		
		// case 1
	/*	int a = 10;
		System.out.println(a);  //10
		
		
		a++;
		System.out.println(a);   //11
	*/	
/*		// case 2 -post increment
		int a =10;
		int res = a++;   // first assinment happen then increnment happen this is called post increment
		System.out.println(res);
		System.out.println(a);
	*/
		//case - 3 - pre increment
		int a =10;
		int res = ++a; 
		System.out.println(res);  //11
		System.out.println(a);   //11
	}

}
