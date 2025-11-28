package test1;

import javax.naming.spi.DirStateFactory.Result;


public class MultiplePrograms {


	public static int fac(int n)
	{
		    int fact=1;
			for(int i=1;i<=n;i++)
			{
				fact= fact*i;
				
			}
			
			System.out.println(fact);// 1, 2, 6, 24, 120
			return fact;
		}
	
	public static int armStrongno(int n)
	{
		int result=0;
		int arm=n;
		
		while(n!=0)
		{
			int digit = n%10;
			result = result + digit*digit*digit;
			n= n/10;
		}
		
		if(result==arm)
		{
			System.out.println("armstrong no");
		}
		else
		{
			System.out.println("Not an armstrong no");
		}
		
		return result;
	}

	public static void swapNo(int a, int b)
	{
		b = a+b; // 10, 20
		a= b-a; 
		b= b-a;
		
		System.out.println(a + "," + b);
	}
	
	public static void primeNo(int n)
	{
		
			if(n%2==0)
			{
				System.out.println("No is not prime");
			}
			else
			{
				System.out.println("No is prime");
			}
		
	}

	public static void main(String[] args) {

     String Str1=new String("abc");
     String Str2= new String("abc"); 

     if(Str1==Str2)
     {
    	 System.out.println("both the strings are equal");
     }
     else
     {
    	 System.out.println("not");
     }
     
     StringBuilder sb = new StringBuilder("testing");
     sb.reverse();
     
     System.out.println(sb);
     
     
     String s3= "test";
     s3.concat("ing");
     String s4=s3.substring(1, 3);
     
     System.out.println(s4);
     
     

	}

}
