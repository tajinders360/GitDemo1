package test.test;

public class sorting {

	public static int sorting1(int[] n)
	{
		int i,j=0;
		int index =0;
		for(i=0;i<n.length;i++)
		{
			for( j=1;j<n.length;j++)
			{
				if(n[j-1]<n[j])
				{
 					index =n[j-1];
					n[j-1]=n[j];
					n[j]=index;
				}
			}
		}
		return index;
	}


	public static void main(String[] args) {
		int[] n= {12,46,11,23};
		sorting1(n);
		for(int k=0;k<n.length;k++ )
		{

			System.out.println("Sorted no :" +n[k]);
		}

	}
}
