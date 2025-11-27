package seleniumTests;

import java.io.File;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Set;
import java.util.concurrent.TimeUnit;

import javax.imageio.ImageIO;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;
import io.github.bonigarcia.wdm.WebDriverManager;
//import ru.yandex.qatools.ashot.AShot;
//import ru.yandex.qatools.ashot.Screenshot;
//import ru.yandex.qatools.ashot.shooting.ShootingStrategies;


public class PracticeSeleniumScenarios {

	WebDriver driver;

	WebElement ele = null;

	@Test(groups = {"test"})
	public void launchApplication() {
		WebDriverManager.chromedriver().setup();
		driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
        driver.manage().window().maximize();
        driver.get("https://www.airbnb.co.in/s/India/");
        driver.close();
       // takeFullScreenshot("test");
        
        String handle= driver.getWindowHandle();
        Set<String> winHandle= driver.getWindowHandles();
        
        for(String win: winHandle) {
        	if(!win.equals(handle)) {
        		
        		driver.switchTo().window(win);
        	}
        }
	}
	
	@Test()
	public void launchApplication1(){
		WebDriverManager.chromedriver().setup();
		driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
        driver.manage().window().maximize();
        driver.get("https://www.toolsqa.com/");
        driver.close();
	}

	public void takeFullScreenshot(String methodName) {
		DateFormat dateFormat = new SimpleDateFormat("yyyy_MM_dd_HH_mm_ss");
		Date d = new Date();
		String location=System.getProperty("user.dir") + File.separator + "Drivers" + methodName + "_" + dateFormat.format(d) + ".jpeg";
		//File srcFile= ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		//File destFile =new File(location);
	    try {
			//FileUtils.copyFile(srcFile, destFile);
		} catch(Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	    
	//    Screenshot screenshot=new AShot().shootingStrategy(ShootingStrategies.viewportPasting(1000)).takeScreenshot(driver);
        try {
      //      ImageIO.write(screenshot.getImage(),"PNG",new File(location));
        } catch (Exception e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
   }

}
