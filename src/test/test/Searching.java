package test.test;

import java.util.Scanner;

class Searching
{
	public static void main(String args[])
	{   
		int[] b={10,15,5,12,3};
		for (int i=0;i<b.length;i++)
		{
			int no =10;

			if (b[i]==no)
			{

				
				System.out.println("Value " + no + " at index " + i  );
				break;
			}
			else
			{
				System.out.println("Number is not present in the array");		
				break;
			}
		}

	}
}


