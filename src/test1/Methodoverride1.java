package test1;

class calc
{
	public void show()
	{
	  System.out.println("method overriding");
	}
}
class Test1 extends calc
{
	public void show()
	{
	  System.out.println("to override the method");
	}
}

public class Methodoverride1 {

	public static void main(String[] args) {
		
		Test1 t1=new Test1();
		t1.show();
		modifiers m1=new modifiers();
		System.out.println(m1.rollno);
m1.show();
	}

}
