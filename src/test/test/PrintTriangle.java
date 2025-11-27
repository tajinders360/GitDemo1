package test.test;


public class PrintTriangle {

	public static void main(String[] args) {

		/*
		 * logic 1
		 * 
		 */
		 
		for(int i=1;i<=10;i++)
		{
			for (int j=1;j<=i+1;j++)
			{

				System.out.print(j);
			}
			
			System.out.println("");
		}
		
		
		/*
		 * Logic 2
		 * 
		 * 
		 */
		
		for (int i=1;i<=4;i++)
		{
			for (int j=4;j>=i;j--)
			{
				
				System.out.print("*");
				
			}
			System.out.println("");
		}

	}

}
