package Day11;

public class GreetingMain {
 
	public static void main(String[] args) {
		
		
		Greetings gr = new Greetings();
		
		gr.m1();  //1
		
		String s = gr.m2();   //2 
		System.out.println(s);
		
		gr.m3("John");  //3
		
		String sr = gr.m4("David");  //4
		System.out.println(sr);
		
	}
}
