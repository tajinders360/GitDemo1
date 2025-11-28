package test.test;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.*;
import java.util.List;

public class Demo {

	static WebDriver driver;

	@Test		

	public void run() throws MalformedURLException, IOException
	{
		WebDriverManager.chromedriver().setup();
		driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://www.zlti.com");
		String url="";

		  List<WebElement> links= driver.findElements(By.tagName("a"));
		  
		  ArrayList<String> hrefs = new ArrayList<String>(); 
		  
		  for(WebElement we:links)
		  {
		      hrefs.add(we.getAttribute("href"));

		  }
		  for (String href : hrefs)
		  {
		      HttpURLConnection huc = (HttpURLConnection)new URL(url).openConnection();
			  huc.connect();
			  if(huc.getResponseCode()>=400)
			  {
			    System.out.println(url + "is a broken link");
			  }
			  else if (huc.getResponseCode()==200)
			  {
			     driver.navigate().to(href);
			     System.out.println(href + "is a valid link");
		      }
	}
	}
	public static void main(String[] args) {

		try {
			System.setProperty("webdriver.chrome.driver","E:\\Selenium\\test\\WebDriver\\chromedriver.exe");
			driver= new ChromeDriver();
			driver.get("http://selenium-webdriver.com/files/minion.zip");

			Thread.sleep(3000);    
			Robot rb = new Robot();

			rb.keyPress(KeyEvent.VK_TAB);

			rb.keyPress(KeyEvent.VK_TAB);

			rb.keyPress(KeyEvent.VK_ENTER);

		}

		catch(Exception e)
		{

		}

		driver.get("https://www.guru99.com/implicit-explicit-waits-selenium.html");
		driver.manage().window().maximize();
		Actions action = new Actions(driver);
		action.keyDown(Keys.CONTROL);

	}

}
