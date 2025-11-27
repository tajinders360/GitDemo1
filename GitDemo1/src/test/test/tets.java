package test.test;

import java.util.Scanner;

public class tets 
{
	public static int fab(int count)
	{
		int n1= 0, n2=1, n3 = 0;

		System.out.print(n1 + " " + n2 );
		
		for (int i=2;i<count;i++)
		{
			n3 = n1+n2;
			System.out.print(" " +n3);
			n1=n2;
			n2=n3;
		}
		return n3;
		
	}
	
	public static String reverseword(String str)
	{
		
		String words[] =str.split(" ");
		
		String outPutString = " ";
		
		
		for (int i=words.length-1;i>=0;i--)
		{
			
			outPutString = outPutString + words[i] + " ";
		}
		
    	return outPutString;
		
	}
	
	
	public static String reverseStringWordByWord(String str)
	{
		
		String words[] =str.split(" ");
		
		String outPutString = " ";
		
		for (int i=0;i<words.length;i++)
		{
			String word= words[i];
			
			String outputWord= "";
			
			for (int j=word.length()-1;j>=0;j--)
			{
				
				outputWord= outputWord + word.charAt(j);
				System.out.print(outputWord + " ") ;
			}
			
			outPutString = outPutString + outputWord + " ";
		}
		
    	return outPutString;
	}
	
	
	
	
	public static void main(String[] args) 
	{
		fab(20);
		System.out.println();
		System.out.println(reverseword("Reverse the String by word"));
		
		System.out.println(reverseStringWordByWord("This is new"));
	}
}