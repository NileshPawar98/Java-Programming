package Day13;



public class Thiskeyword {

	int x, y; // Class Variables / Instance variables
/*
	Thiskeyword(int a, int b) 
	{
		this.x = a;
		this.y = b;
	}	*/
	
	void setData(int x, int y)
	{
		this.x=x;
		this.y=y;
	}

	void display() {
		System.out.println(x);
		System.out.println(y);
	}

	public static void main(String[] args) {
		
	//	Thiskeyword th = new Thiskeyword(100,200);
		
		Thiskeyword th = new Thiskeyword();
		th.setData(100, 200);
		th.display();
	}

}
