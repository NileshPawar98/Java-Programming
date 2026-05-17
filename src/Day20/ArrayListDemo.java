package Day20;

import java.util.ArrayList;
import java.util.Iterator;

public class ArrayListDemo {

	public static void main(String[] args) {

		//Declaration
		ArrayList mylist = new ArrayList();
		//List mylist = new ArrayList();
		//ArrayList <String>mylist = new <String>ArrayList();
		
		//Adding Data into Arraylist
		mylist.add(100);
		mylist.add(10.5);
		mylist.add("Welcome");
		mylist.add('A');
		mylist.add(true);
		mylist.add(100);
		mylist.add(null);
		mylist.add(null);
		
		//Size of Arraylist
		System.out.println("Size of an Arraylist: "+mylist.size());  //
		
		//Printing Arraylist
		System.out.println("Printing Data from Arraylist: "+mylist);  //[100, 10.5, Welcome, A, true, 100, null, null]

		//Remove element from Arraylist
		mylist.remove(5);  // Here 5 is Index of element
		System.out.println("After Removing: "+mylist);  //[100, 10.5, Welcome, A, true, null, null]

		//Insert element in the arraylist
		mylist.add(2, "Java");
		System.out.println("After Insertion: "+mylist);  //[100, 10.5, Java, Welcome, A, true, null, null]
		
		//Modify Element in the arraylist (Modify/replace/change)
		mylist.set(2, "Python");
		System.out.println("After replacing: "+mylist);  //[100, 10.5, Python, Welcome, A, true, null, null]

		//Access Specific Element from Arraylist
		System.out.println(mylist.get(3));
		
		//Reading all the element from Arraylist
		//Using Normal for loop
		for(int i = 0; i<=mylist.size()-1; i++)
		{
			  System.out.println(mylist.get(i));
		}
		
		//Using for each loop/Enhance for loop
		for(Object x:mylist)
		{
			System.out.println(x);
		}
		//By using iterator
		Iterator it =mylist.iterator();  // this is not object we are storing itertor output in Iterator Variable, Whenever you will see new Keyword
		
		
		while(it.hasNext()) 
		{
			System.out.println(it.next());
			
		}
		
		//Checking Arraylist is Empty or not
		System.out.println("Is Arraylist Empty..?"+mylist.isEmpty());
		
		//Remove all the elements from array list
		ArrayList mylist2 = new ArrayList();
		mylist2.add(100);
		mylist2.add("Welcome");
		
		mylist.removeAll(mylist2);
		System.out.println("After Removing multiple elements: "+mylist);
		
		//Remove all the Element/clear
		mylist.clear();
		System.out.println("Is Arraylist Empty..?"+mylist.isEmpty());  //true
		
		
		}
		
	}


