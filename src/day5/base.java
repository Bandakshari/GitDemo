package day5;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class base {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
	    //driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);// Wait for 5 sec fail , We need to declare 5 is ms or secs
	    WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(5));
	    
		String[] items = {"Cucumber","Brocolli","Mushroom","Corn"};
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
		Thread.sleep(2000);
		addItems(driver, items);// need to make method as static cuz we are not declaring object
		driver.findElement(By.cssSelector("img[alt='Cart']")).click();
		driver.findElement(By.xpath("//button[contains(text(),'PROCEED TO CHECKOUT')]")).click();
		w.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("input.promoCode")));
		driver.findElement(By.cssSelector("input.promoCode")).sendKeys("rahulshettyacademy");
		driver.findElement(By.cssSelector("button[class='promoBtn']")).click();
		//explicit wait, It target only specific element.
		
		w.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("span.promoInfo")));
		
		System.out.println(driver.findElement(By.cssSelector("span.promoInfo")).getText());
		
		
		
		
			}
	public static void addItems(WebDriver driver,String[] items)
	{
		
		int j=0;
		List<WebElement> products= driver.findElements(By.cssSelector("h4.product-name"));
		for(int i=0;i<products.size();i++)
			{
			 String[] name= products.get(i).getText().split("-");
			 String formattedname= name[0].trim();
			 //check wheather name you extracted is present in array or not-
			 //covert arrays into arraylist
			 List itemsList = Arrays.asList(items);
			 if(itemsList.contains(formattedname))
					 {
				 j++;
				 driver.findElements(By.xpath("//div[@class='product-action']/button")).get(i).click();// click on add to cart	
				
					 }
			 if(j==items.length)
			 {
				 break;
			 }
		}

	}
}


