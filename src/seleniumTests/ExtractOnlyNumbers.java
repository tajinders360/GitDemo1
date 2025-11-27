package seleniumTests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ExtractOnlyNumbers {

	public static void main(String[] args) {

		/*
		 * System.setProperty("webdriver.chrome.driver",
		 * "E:\\Selenium\\Practice\\Drivers\\chromedriver.exe"); WebDriver driver= new
		 * ChromeDriver(); driver.get("https://www.toolsqa.com/selenium-tutorial/");
		 */

		long sum = 0;
		String str = "ab&50fg$%30#7,(40,50";

		//String[] res = str.replaceAll("[^0-9]", " ").trim().replaceAll("() +", " ").split(" ");
		String[] res = str.replaceAll("[^0-9]", " ").trim().replaceAll("() +", " ").split(" ");
		
		
		for (int i = 0; i <= res.length - 1; i++) {
			
			System.out.println(Long.parseLong(res[i]));
			sum = sum + Long.parseLong(res[i]);
		}

		System.out.println(sum);

	}

}
