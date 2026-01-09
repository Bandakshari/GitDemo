package day7;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.apache.commons.io.FileUtils;

public class Micellaneous {

	public static void main(String[] args) throws IOException {
	
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://google.com");
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies(); 
		// driver.manage().deleteCookieNamed("asdf"); //if we want to delete the cookie which we know name
		
           //To take screenshot
		File src= ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);//takes ss and stores in src
		FileUtils.copyFile(src, new File("C:\\Users\\bandakshari.umesh\\Downloads\\Selenium\\SeleniumPractice\\screenshot.png"));// copy that file
	}

}
