package test.test;


public class primenumber {

	public static void main(String[] args) {

		/*
		 * 
		 *  Logic 1
		 * 
		 */
		int number=23;
		
			if(number%2==0)
			{
				System.out.println("number is not prime");
			}

			else			{
				System.out.println("number is  prime");
			}
	
		/*
		 * 
		 * Logic 2
		 */


		for(int j=2;j<=100;j++)
		{
			boolean isPrime = true;
			//for(int k=j/2;k>2;k--)
			for(int k=2;k<j;k++)
			{
				if(j%k==0)
				{

					isPrime=false;
					break;
     			}
			}
			if(isPrime)
			{

			System.out.print(j + " ");
			}
		}
	}



}
