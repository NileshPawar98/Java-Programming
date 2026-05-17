package Day20;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;

public class HashMapDemo {

	public static void main(String[] args) {

		//Declaration
		//HashMap map = new HashMap();
		//Map hm = new HashMap();
		HashMap<Integer, String> hm = new HashMap<Integer, String>();
		
		
		
		//Adding pair
		hm.put(101, "John");
		hm.put(102, "Scott");
		hm.put(103, "Mary");
		hm.put(104, "Scott");
		hm.put(102, "David");
		
		System.out.println(hm);  //{101=John, 102=David, 103=Mary, 104=Scott}
		System.out.println("Size of HashMap: "+hm.size());  //4
		
		
		//Remove pair
		hm.remove(103); // 103 Is key of the Pair
		System.out.println("After Removing Pair: "+hm);  //{101=John, 102=David, 104=Scott}

		//Access Value of the key
		System.out.println(hm.get(102));  // 102 is key   //David

		//Get all the keys from Hashmap
		System.out.println(hm.keySet());  //[101, 102, 104]
		System.out.println(hm.values());  //[John, David, Scott]
		System.out.println(hm.entrySet());  //[101=John, 102=David, 104=Scott]
		
		
		//Reading data from Hashmap
		
		//using for each
		
		for(int k: hm.keySet())
		{
			System.out.println(k+"  "+hm.get(k));
		}
		System.out.println();
		//Using Iterator
		Iterator<Entry<Integer, String>> it = hm.entrySet().iterator();
		
		while(it.hasNext()) 
		{
			Entry <Integer,String> entry= it.next();
			System.out.println(entry.getKey()+"  "+entry.getValue());
		}
		
		hm.clear();   //Clear all Elements
		System.out.println(hm.isEmpty());   
		
	}

}
