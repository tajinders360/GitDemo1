package test.test;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Properties;
import java.util.concurrent.TimeUnit;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.dom4j.Document;
import org.dom4j.io.SAXReader;


import io.github.bonigarcia.wdm.WebDriverManager;
import okio.Timeout;

public class testing
{
	static WebDriver driver;

	/*@BeforeClass
	public void Setup()
	{
		System.setProperty("webdriver.chrome.driver","E:\\Selenium\\test\\WebDriver\\chromedriver.exe");
		driver= new ChromeDriver();
		driver.get("http://shopping.rediff.com/");
		driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
		driver.manage().window().maximize();
	}*/


	@Test(priority=0)
	public void test4() throws Exception
	{
		try
		{
			//System.setProperty("webdriver.chrome.driver","E:\\Selenium\\test\\WebDriver\\chromedriver.exe");
			WebDriverManager.chromedriver().setup();
			driver= new ChromeDriver();
			driver.get("https://money.rediff.com/gainers/bsc/daily/groupa/");
			driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
			driver.manage().window().maximize();
			List<WebElement> tb= driver.findElements(By.xpath("//table[@class='dataTable']/tbody/tr"));
			int rowsize= tb.size();
			System.out.println(rowsize);
			Thread.sleep(2000);	
			//JavascriptExecutor js = (JavascriptExecutor) driver;
			//js.executeScript("window.scrollBy(0,1000)");
			//Thread.sleep(5000);
			driver.findElement(By.xpath("//table[@class='dataTable']/tbody/tr["+rowsize+"]/td[1]")).click();
			Thread.sleep(5000);
			Assert.assertTrue(driver.findElement(By.xpath("(//h1[text()='Tata Chemicals Ltd.'])[1]")).isDisplayed());
			
			/*for(WebElement el: tb)
			{
			int rowsize= tb.size();
			System.out.println(rowsize);
			Thread.sleep(2000);	
			driver.findElement(By.xpath("//table[@class='dataTable']/tbody/tr["+rowsize+"]/td[1]")).click();
			Thread.sleep(5000);
				
			}*/
			
				
			
		}
		catch(Exception e)
		{

		}


		//List<WebElement> listOfElements = driver.findElements(By.xpath("//div"));

	}















	//@Test(priority=0)
	public void test() throws Exception {
		System.out.println("test");
		String Dest="E:\\Selenium\\test\\Screenshots\\test.png";
		File dest= new File(Dest);
		File src= ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(src,dest);


		//WebDriverWait wait = new WebDriverWait(driver, 10);
	}

	//@Test(priority=2)
	public void test2() throws Exception, IOException {

		File f = new File("E:\\Selenium\\test\\DataFiles\\app.properties");
		Properties prop= new Properties();
		prop.load(new FileInputStream(f));
		System.out.println(prop.getProperty("NAME"));

		//******************************************************

		File f1 = new File("E:\\Selenium\\test\\DataFiles\\test.xml");

		SAXReader reader= new SAXReader();

		Document doc = reader.read(f1);

		System.out.println(doc.selectSingleNode("//test/value1").getText());



		//	driver.quit();
	}

	//@Test(priority=1)
	public void test1() throws Exception {
		System.out.println("test1");

		File f= new File("E:\\Selenium\\test\\DataFiles\\testing.xlsx");
		FileInputStream fs = new FileInputStream(f);
		Workbook  text = new XSSFWorkbook(fs);

		Sheet sh = text.getSheet("Sheet1");

		int totalrows= sh.getLastRowNum()-sh.getFirstRowNum();

		for(int i=0;i<=totalrows;i++)
		{
			Row row= sh.getRow(i);

			for (int j=0;j<row.getLastCellNum();j++)
			{

				System.out.print(row.getCell(j).toString() +  "|| ");
			}
			System.out.println();
		}
	}
}
