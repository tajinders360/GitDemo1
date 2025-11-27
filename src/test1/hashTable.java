package test1;

import java.util.Hashtable;

public class hashTable {
	
	int a= 10;
	 long b = a;
	 
	 int c=  (int) b;

	public static void main(String[] args) {
		Hashtable<Integer, String> hm = new Hashtable<Integer, String>();
		hm.put(1, "test");
		hm.put(3, "t");
		hm.put(2, "test1");
		//hm.put(4, null);
		System.out.println(hm);
	}

}
