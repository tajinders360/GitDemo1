package test.test;
public class abstractclass {
	
	 public static void main(String args[]) {
	      Mango m = new Mango();
	      Apple a = new Apple();
	      m.fruitInfo();
	      a.fruitInfo();
	   }
		
	}




abstract class Fruit {
	   // abstract method ( will be defined in subclass )
	  abstract void fruitInfo();
	}

	class Mango extends Fruit {
	   void fruitInfo() {
	      System.out.println("My name is Mango. I am a fruit");
	   }
	}

	class Apple extends Mango {
	   void fruitInfo() {
	      System.out.println("My name is Apple. I am a fruit");
	   }
	}
	
	 
	
	


