package day6;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Scope {

	public static void main(String[] args) throws InterruptedException {
		
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.manage().window().maximize();
		//Give a count of the links
		System.out.println(driver.findElements(By.tagName("a")).size());		
		// Give a count of footer page. Limiting webdriver scope
		WebElement footerdriver= driver.findElement(By.id("gf-BIG"));// limiting scope
		System.out.println(footerdriver.findElements(By.tagName("a")).size());
		Thread.sleep(1000L);
		//Get the links of first column in footer section
		WebElement Columndriver= footerdriver.findElement(By.xpath("//table/tbody/tr/td[1]/ul"));
		System.out.println(Columndriver.findElements(By.tagName("a")).size());
		
		//click on each link and check if that link is openeing
		for(int i=1;i<Columndriver.findElements(By.tagName("a")).size();i++)
		{
			String clickonlink= Keys.chord(Keys.CONTROL,Keys.ENTER);
			Columndriver.findElements(By.tagName("a")).get(i).sendKeys(clickonlink);
			Thread.sleep(5000L);
		}//opens all the tabs
			Set<String> abc = driver.getWindowHandles();  // To get the links //4//Getwindowhandales we need to give set
			Iterator<String> it  = abc.iterator();  //iterator helps to navigate from one tab to other
			
			while(it.hasNext())
			{
			    driver.switchTo().window(it.next());
			    System.out.println(driver.getTitle());
			}
			
			
		}
		
        
	}


