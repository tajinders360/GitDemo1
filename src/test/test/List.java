package test.test;
import java.util.*;

public class List {

	public static void main(String[] args) {

		ArrayList<String> str= new ArrayList<String>();
		str.add(0, "one");
		str.add(1, "second");
		str.add(2, "third");
		//System.out.println("print the list : " + str);
		
		//str.remove(1);
		
		//System.out.println("print the list again : " + str);
		
		Iterator<String> itr= str.iterator();
		while(itr.hasNext())
		{
			System.out.println(itr.next());
			
		}
		
		
		ArrayList alldatatype= new ArrayList();
		alldatatype.add(0, '1');
		alldatatype.add(1, "test");
		alldatatype.add(2,'c');
		
		System.out.println("Print the alldatatype list : " + alldatatype);

		
		System.out.println("\n==> Advance For Loop Example..");
		for (String temp : str) {
			System.out.println(temp);
		}
		
		
		/* This is how to declare HashMap */
	      HashMap<Integer, String> hmap = new HashMap<Integer, String>();

	      /*Adding elements to HashMap*/
	      hmap.put(12, "Chaitanya");
	      hmap.put(2, "Rahul");
	      hmap.put(7, "Singh");
	      hmap.put(49, "Ajeet");
	      hmap.put(3, "Anuj");
      
          System.out.println(hmap);   	 	
		
		Set<Integer> hs=  hmap.keySet();
		System.out.println(hmap.get(hs));
		    
		
		
		
		
		
		
	}

}
