package day1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class SelIntroduction {

	public static void main(String[] args) {
		//Invoking browser
		//Chrome-->chromeDriver-->methods close
		//Firefox-->FirefoxDriver-->method close
		// WebDriver close get
		//WebDriver methods +class methods
		//chromeDriver.exe --> launches chrome browser
		//step to invoke chromeDriver
		//selenium Manager
		
		//System.setProperty("webdriver.chrome.driver","\"C:\\Users\\bandakshari.umesh\\Downloads\\chromedriver-win64\\chromedriver-win64\"");
		WebDriver driver = new ChromeDriver();
		
		
		//Firefox launch
		//geckodriver
		/*System.setProperty("webdriver.gecko.driver","\"C:\\Users\\bandakshari.umesh\\Downloads\\geckodriver-v0.36.0-win-aarch64\\geckodriver.exe\"");
		WebDriver driver = new FirefoxDriver();
		*/
		
		//Edge browser
		/*System.setProperty("webdriver.edge.driver","C:\\Users\\bandakshari.umesh\\Downloads\\edgedriver_win64.exe");
		WebDriver driver = new EdgeDriver();
		*/
		
		driver.get("https://rahulshettyacademy.com/"); // to go to website
		System.out.println(driver.getTitle()); // To see the title in output
		System.out.println(driver.getCurrentUrl());//To see current url in output
		driver.close();//Close the current window, quitting the browser if it's the last window currently open.
		//driver.quit(); //Quits this driver, closing every associated window.	
	}

}
