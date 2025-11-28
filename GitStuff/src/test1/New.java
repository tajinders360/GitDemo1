package test1;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

public class New {
	static void reverseString(String n, String n1) {
		n = n + n1;// test user
		n1= n.substring(0, n1.length());
		n=n.substring(n1.length());
		System.out.println("n1:" +n1);
		System.out.println("n:" +n);
		
	}
	
	static void hashMapImp(String str) {
		char[] c= str.toCharArray();
		HashMap<Character, Integer> hm = new HashMap<>();
		
		for(char c1:c) {
			if(hm.containsKey(c1)) {
				hm.put(c1,hm.get(c1)+1);
			}else {
				hm.put(c1, 1);
			}
		}
		System.out.println(hm);
		
		Set<Character> hs = hm.keySet();
		
		for(char c1:hs) {
			
			if(hm.get(c1)>1)
			{
				System.out.println("dup char is:" + c1 + "=" +hm.get(c1) );
			}
			
		}
		
      }
	

	public static void main(String[] args) {
	     //reverseString("test", "user");
		hashMapImp("testing");
	}
}
