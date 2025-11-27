package test.test;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

public class SortingNew {
	public static int sorting(int[] ar)
	{
		int temp=0;
		for(int i=0;i<=ar.length-1;i++)
		{
			for (int j=1;j<=ar.length-1;j++)
			{
				//ar[j-1]>ar[j] // ascending
				if(ar[j-1]<ar[j])//descending
				{
					temp= ar[j-1];
					ar[j-1]=ar[j];
					ar[j]=temp;					
				}
			}
		}
		return temp;
	}


	public static String duplChar(String inputString)
	{
		HashMap<Character, Integer> hm = new HashMap<Character, Integer>();
		char[] ch = inputString.toCharArray();	
		for(Character c: ch)
		{
			if(hm.containsKey(c))
			{
				hm.put(c, hm.get(c)+1);
			}
			else
			{
				hm.put(c, 1);
			}
		}
		System.out.println(hm);

		Set<Character> st = hm.keySet();

		for(char ch1:st)
		{
			if(hm.get(ch1)>1)
			{
				System.out.println("char" +ch1 + ":" + hm.get(ch1));

			}
		}
		return inputString;


	}


	public static void main(String[] args) {

		
		String st= "abc123@%%&";
		System.out.println(st.replaceAll("[^a-zA-Z]", "")); //extract numbers output :abc
		
		System.out.println(st.replaceAll("[^0-9]", "")); //extract string output : 123
		
		System.out.println(st.replaceAll("[^a-zA-Z0-9]", "")); //extract string and numbers output: abc123
		
		
		
		int[] n = {13, 25 , 28, 14};

		sorting(n);

		for (int k=0;k<=n.length-1;k++)
		{
			System.out.print(n[k] + " ");

		}


		// occurence and duplicate characters	

       duplChar("Fresh Fish");
	}
}