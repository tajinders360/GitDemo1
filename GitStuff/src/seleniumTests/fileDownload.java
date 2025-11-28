package seleniumTests;

import java.io.File;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class fileDownload {
	
	public static String filePath= System.getProperty("user.dir") + "\\Download\\Introduction to API.pdf";
    WebDriver driver;
	
    @Test
	public void download()
	{
		WebDriverManager.chromedriver().setup();
        ChromeOptions op = new ChromeOptions();
		op.addExtensions(new File(filePath));
		driver= new ChromeDriver(op);
		driver.manage().window().maximize();
	    driver.get("http://spreadsheetpage.com/index.php/file/C35/P10/");
	    driver.findElement(By.linkText("smilechart.xls")).click();
		
	}

}
