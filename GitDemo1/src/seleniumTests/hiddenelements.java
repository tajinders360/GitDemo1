package seleniumTests;

import java.io.File;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxProfile;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.ie.InternetExplorerOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class hiddenelements {

	static WebDriver driver;

	void launchBrowser() {

		WebDriverManager.chromedriver().setup();
		// ChromeOptions options = new ChromeOptions();
		// options.addArguments("--headless");
		driver = new ChromeDriver();
		driver.manage().window().maximize();
	}
	
      void handleAutoComplete() {
     	launchBrowser();
  		driver.get("https://demoqa.com/auto-complete");
  		try {
  			Thread.sleep(2000);
  		} catch (InterruptedException e1) {
  			// TODO Auto-generated catch block
  			e1.printStackTrace();
  		}
    	  
      }
	
	@Test(enabled = false)
	void handleChildWindows() {
		launchBrowser();
		driver.get("https://demoqa.com/browser-windows");
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}

		driver.findElement(By.id("tabButton")).click();

		String parentWindow = driver.getWindowHandle();

		for (String childWindow : driver.getWindowHandles()) {
			if (!childWindow.equals(parentWindow)) {
				driver.switchTo().window(childWindow);
				try {
					Thread.sleep(3000);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				driver.manage().window().maximize();
				String heading = driver.findElement(By.id("sampleHeading")).getText();
				System.out.println(heading);
				Assert.assertEquals(heading, "This is a sample page");
				driver.close();
			}
		}

		driver.switchTo().window(parentWindow);
		String title = driver.getTitle();
		System.out.println(title);
		Assert.assertEquals(title, "ToolsQA");
		driver.close();
	}
	
     @Test 	
	void getTable() {
		
    	launchBrowser();
		driver.get("https://demoqa.com/webtables");
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
          List<WebElement> wt= driver.findElements(By.xpath("//div[@class='rt-tbody']//div[@role='gridcell']"));
        		  
	      int size= wt.size();
	      
	      for(WebElement we: wt) {
	    	  String text=we.getText();
	    	  if(text.equalsIgnoreCase("Cierra")) {
		  
	    	    driver.findElement(By.id("edit-record-1")).click();
	    	    driver.findElement(By.id("firstName")).clear();
	    	    driver.findElement(By.id("firstName")).sendKeys("test");
	    	    driver.findElement(By.id("submit")).click();
	    	       	    
        	  }
	       }
	      
	      String text= driver.findElement(By.xpath("//div[text()='First Name']/following::div[@role='gridcell'][1]")).getText();
	      System.out.println(text);
		  Assert.assertEquals(text, "test");
          driver.close();
	}
	

	public static void main(String[] args) throws InterruptedException {

		/*
		 * WebDriverWait wait = new WebDriverWait(driver, 10);
		 * wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("")));
		 * 
		 * JavascriptExecutor js = (JavascriptExecutor)driver;
		 * js.executeScript("window.scrollBy(0,450)", "");
		 * 
		 * ChromeOptions co= new ChromeOptions();
		 * co.setCapability(CapabilityType.ACCEPT_SSL_CERTS, true);
		 * //DesiredCapabilities cap = DesiredCapabilities.chrome();
		 * //cap.setCapability(CapabilityType.ACCEPT_SSL_CERTS, true); driver= new
		 * ChromeDriver(co);
		 * 
		 * InternetExplorerOptions cap1 = new InternetExplorerOptions();
		 * cap1.setCapability(CapabilityType.ACCEPT_SSL_CERTS, true); driver = new
		 * InternetExplorerDriver(cap1);
		 * 
		 * FirefoxProfile fd= new FirefoxProfile();
		 * fd.setAcceptUntrustedCertificates(true);
		 * fd.setAssumeUntrustedCertificateIssuer(true); driver = new FirefoxDriver();
		 * 
		 * String driverPath = System.getProperty("user.dir") + File.separator +
		 * "WebDriver" + File.separator + "chromedriver.exe";
		 * 
		 * System.setProperty("webdriver.chrome.driver",
		 * "E:\\Selenium\\test\\WebDriver\\chromedriver.exe"); driver= new
		 * ChromeDriver(); driver.get(
		 * "http://seleniumpractise.blogspot.com/2016/08/how-to-automate-radio-button-in.html"
		 * ); driver.manage().window().maximize();
		 */

		/*
		 * ArrayList<String> ar = new ArrayList<String>(driver.getWindowHandles());
		 * driver.switchTo().window(ar.get(1));
		 * 
		 */

		// driver.switchTo().alert().accept();

		// driver.switchTo().alert().dismiss();

	}

}
