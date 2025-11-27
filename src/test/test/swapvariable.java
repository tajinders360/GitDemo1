package test.test;

import java.util.Scanner;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class swapvariable {
	WebDriver driver;
	@Test
	public void driver()
	{
		WebDriverManager.iedriver().setup();
		driver= new  InternetExplorerDriver();
		
	}
	
	
	public static void main(String args[])
	{   
		/*
		 * 
		 * Logic 1
		 */
		int a=-10;
		int b=30;
		
		b=a+b;
		a=b-a;
		b=b-a;
	    System.out.println("Value of a= " + a +  "\n"  + "Value of b= " + b );
	    
	    
	    String str;
	      String numbers;
	       
	      Scanner SC=new Scanner(System.in);
	       
	      System.out.print("Enter string that contains numbers: ");
	      str=SC.nextLine();
	       
	      //extracting string
	      numbers=str.replaceAll("[^0-9]", "");
	       
	      System.out.println("Numbers are: " + numbers);
	     
	    
	}

}
