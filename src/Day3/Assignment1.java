package Day3;

public class Assignment1 {

	public static void main(String[] args) {

		int num1 =12, num2=80;
		
		System.out.println("Before swapping ");
		System.out.println(" Value of num1: "+num1);
		System.out.println(" Value of num2: "+num2);
		
		num1=num1+num2;
		num2=num1-num2;
		num1=num1-num2;
		
		System.out.println("After Swapping ");
		System.out.println("Value of num1 "+num1);
		System.out.println("Value of num2 "+num2);
		
	}

}
