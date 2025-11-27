package test1;

import java.util.Arrays;  

public class anagram {  
    static void isAnagram(String str1, String str2) {  
     
    	String s1= str1.replaceAll("\\s", "");
    	String s2= str2.replaceAll("\\s", "");
    	
    	boolean status= true;
    	if(s1.length()!=s2.length())
    	{
    		System.out.println("Strings are not of equal length");
    		status= false;
    	}
    	
    	else
    	{
    		char[] c1= s1.toCharArray();
    		char[] c2= s2.toCharArray();
    		
    		Arrays.sort(c1);
    		Arrays.sort(c2);
  
    		status= Arrays.equals(c1, c2);
    	}
    	
    	if(status)
    	{
    		System.out.println(s1 + "and " + s2 + " are anagrams "  );
    		
    	}
    	else {  
            System.out.println(s1 + " and " + s2 + " are not anagrams");  
        }
       	
    }  
    public static void main(String[] args) {  
        isAnagram("Keep", "Kee");  
    }  
}  
