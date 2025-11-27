package test1;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

@Test
public class test {
	WebDriver driver;

	public void method() throws MalformedURLException, IOException
	{
		WebDriverManager.chromedriver().setup();
		driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://www.zlti.com");
		/*driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		String message = driver.findElement(By.cssSelector("p")).getText();
		System.out.println(message);*/

		String url="";
		List<WebElement> links= driver.findElements(By.tagName("a"));

		ArrayList<String> hrefs = new ArrayList<String>(); 

		for(WebElement we:links)
		{
			hrefs.add(we.getAttribute("href"));

		}
		for (String href : hrefs)
		{
			try
			{
				HttpURLConnection huc = (HttpURLConnection)new URL(url).openConnection();
				huc.setConnectTimeout(3000);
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
			catch(Exception e)
			{
				
			}
		}
	}
}










