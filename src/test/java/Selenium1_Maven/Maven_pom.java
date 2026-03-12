package Selenium1_Maven;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Maven_pom {

	public static void main(String[] args) {
		// system setup practice
		
		System.setProperty("Webdriver.com.driver", "C:\\Users\\Rezai\\OneDrive\\Documents\\ChromeDriver");
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.dell.com/en-us");
		driver.manage().window().maximize();
		
		
		//driver.close();

	}

}
