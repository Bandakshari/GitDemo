package day7;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrokenLinks {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		//driver.findElements(By.tagName("a")).size();
		
		//Use the Java methods to call the urls and get the status code
		//if url is >400 than that url is broken
		driver.findElement(By.cssSelector("a[href*='soapui']")).getAttribute("href");
		


	}

}
