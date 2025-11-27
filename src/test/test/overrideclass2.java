package test.test;


public class overrideclass2 extends overrideclass  {
	
	
  int sum(int a, int b)
	{
		return a+b;
		
	}
	
	public static void main(String args[])
	{
		overrideclass2 r= new overrideclass2();
		int z=r.sum(100, 100);
		System.out.println("Sum of Z: " +z);
		
		
		overrideclass r1= new overrideclass2();
		int z1=r.sum(400, 100);
		System.out.println("Sum of Z: " +z1);
		
	}


}
