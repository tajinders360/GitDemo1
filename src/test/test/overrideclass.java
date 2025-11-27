package test.test;

class overrideclass {

	 overrideclass(){
		System.out.println("Print constructor block");
	}
	
	 overrideclass(int a, int b){
			System.out.println("Print second constructor block");
		}
	
	
  int sum(int a, int b)
	{
		System.out.println("Print the sum");
		return a+ b;
		
	}
	
	static int sub(int a, int b)
	{
		System.out.println("Print the sub");

		return a-b;
		
	}
	
		
	
	public static void main(String args[])
	{

		overrideclass r= new overrideclass();
		overrideclass r1= new overrideclass(10,20);
		//r.sum(10, 20);
		//sub(20,10);

	}

	

}






