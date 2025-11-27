package test1;

import java.util.HashMap;

public class hashMap {

	public static void main(String[] args) {
		
		HashMap<Integer, String> hm = new HashMap<Integer, String>();
		hm.put(1, "test");
		hm.put(null, null);
		hm.put(2, null);
		System.out.println(hm);

	}

}
