package test1;
import java.util.*;
public class ArrayList1 {

   static void listIntersection() {
	   List<String> list = Arrays.asList("red", "blue", "blue", "green", "red");
	   List<String> otherList = Arrays.asList("red", "green", "green", "yellow");
	   
	   otherList.retainAll(list);
	  System.out.println(list);
   }
   
   static void arrayList() {
	   ArrayList<String> list=new ArrayList<String>();
		list.add("Ravi");//Adding object in arraylist  
		list.add("Vijay");  
		list.add("Ravi");  
		list.add("Ajay");
		
		System.out.println(list.get(1));
		
		ListIterator<String> itr= list.listIterator();
		while(itr.hasNext()) {
			
			System.out.println(itr.next());
		}
   }
	
	
	public static void main(String[] args)
	{
		listIntersection();
	}
}
