package Day20;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

public class HashSetDemo {

	public static void main(String[] args) {

		//Declaration
		
		HashSet myset = new HashSet();
		//Set myset  = new HashSet();
		//HashSet <String>myset = new HashSet<String>();
		
		//adding element in to Hashset
		myset.add(100);
		myset.add(10.5);
		myset.add("Welcome");
		myset.add(true);
		myset.add('A');
		myset.add(100);
		myset.add(null);
		myset.add(null);
		
		//Printing HashSet
		System.out.println(myset);  //[null, A, 100, 10.5, Welcome, true]
		
		//Size of HashSet
		System.out.println("Size of Hashset: "+myset.size());
		
		//Removing element 
		myset.remove(10.5);  //10.5 is value ( not an Index)
		System.out.println("After Removing: "+myset);  //[null, A, 100, Welcome, true]

		//Insertion element - not possible
		//Access specific element - Not possible
		
		//Convert HashSet ---> Arraylist
		ArrayList al = new ArrayList(myset);
		System.out.println(al);  //[null, A, 100, Welcome, true]
		System.out.println(al.get(2));  //100
		
		//Read all the element using for each Loop/Enhanced for loop
		for(Object x:myset)
		{
			System.out.println(x);
		}
		System.out.println();
		// Using iterator
		Iterator <Object> it = myset.iterator();
		
		while(it.hasNext())
		{
			System.out.println(it.next());
		}
		
		//clearing all the elements in hashset
		myset.clear();
		System.out.println(myset.isEmpty());
		
		
	}

}
