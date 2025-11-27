package test1;

import java.util.HashSet;

public class hashSet {
	
	public static void main(String[] args) {
		
		HashSet<String> hs= new HashSet<String>();
		hs.add(null);
		hs.add("");
		hs.add("t3");
		hs.add("t4");
		
        System.out.println("Print the Hashmap results");
        for(String a:hs)
        {
        	System.out.println(a);
        }
        
		//HashSet<String> hs1= new HashSet<String>();
		
		//hs1.add("test4");
		hs.remove("test2");
        System.out.println("Print the Hashmap results after removal");
        
        for(String a:hs)
        {
        	System.out.println(a);
        }

	}

}
