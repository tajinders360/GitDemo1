package test1;

public class Adding2array{

	public static void main(String[] args){
		  char[] a1= {'a', 'b', 'c', 'd', 'e'}; 
		  char[] b1= {'1', '2', '3', '4', '5'};
		  
		  int k = 0;
		  for (int a= 0;a<=a1.length-1;a++)
		  { 
			  System.out.print(a1[a] + "" + b1[k] + " "); 
     		  k++;
       	  }
      }
}

