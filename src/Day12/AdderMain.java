package Day12;

public class AdderMain {

	public static void main(String[] args) {

		Adder adobj = new Adder();
		
		adobj.sum();	//1
		
		adobj.sum(100,200);  // 2
		
		adobj.sum(10.5,20);  //4
		
		adobj.sum(10,15.5);  //3
		
		adobj.sum(10,20,30);  //5
		
		//adobj.sum(10.5,20.5,15.0);   //Invalid bcz we not created method with 3 parameters
		
		
		
		
	}

}
