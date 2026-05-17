package Day12;

public class Box {
	
	double width, height, depth;
	
	Box()    //1 Constructor
	{
	/*	width = 0;
		height = 0;
		depth = 0;
		*/
		width=height=depth=0;
	}
	Box(double w, double h, double d)    	 //2 Constructor
	{
		width=w;
		height = h;
		depth = d;
		
	}
	Box(double len)						//3 Constructor
	{
		width=height=depth=len;
	}
	
	double volume()						// Method
	{
		return(width*height*depth);
	}
	
	

}
