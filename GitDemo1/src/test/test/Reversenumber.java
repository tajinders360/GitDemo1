package test.test;

import java.util.Scanner;

public class Reversenumber {

	public static void reverseMethod(int number)
	{
		if (number < 10) {
			   System.out.println(number);
			   return;
		       }
		       else {
		           System.out.print(number % 10);
		           //Method is calling itself: recursion
		           reverseMethod(number/10);
		    }
	}


	public static void reverseWordInMyString(String str)
	{
		String words[]=str.split(" ");

		String outputString="";

		for (int i= 0;i<words.length;i++)
		{
			String word= words[i];
			String outputWord="";
			for (int j=word.length()-1;j>=0;j--)
			{
				outputWord= outputWord + word.charAt(j);

			}

			outputString= outputString + outputWord + " ";
		}

		System.out.println(outputString);
	}


	public static String reverseStringByWord(String str)
	{

		String words[]=str.split(" ");
	
		String outputString="";

		for (int j = words.length-1; j >= 0; j--)
		{
			outputString= outputString + words[j] + " ";
		}
		return outputString;
	}

	public static void reverseString(String str)
	{
		for(int i=str.length()-1;i>=0;i--)
		{
			System.out.print(str.charAt(i));
		}
		System.out.println("");
	}

	public static void main(String args[])
	{
		//reverseMethod(134);
		reverseWordInMyString("JAVA CONCEPT OF THE DAY");
		//reverseString("THIS IS TESTING");
		String result=reverseStringByWord("JAVA CONCEPT OF THE DAY");
		System.out.println(result);
	}

}
