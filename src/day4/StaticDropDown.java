package day4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class StaticDropDown {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		//dropdown with select tag
		WebElement staticDropdown = driver.findElement(By.id("ctl00_mainContent_DropDownListCurrency"));//got the address
		Select dropdown = new Select(staticDropdown);// passed the address to know where that class is present
		dropdown.selectByIndex(3);//If we want to find using index
		System.out.println(dropdown.getFirstSelectedOption().getText());// to know is it the index is crct or wrong.
		dropdown.selectByVisibleText("AED");// If we want to find using text
		System.out.println(dropdown.getFirstSelectedOption().getText());
		dropdown.selectByValue("INR");
		System.out.println(dropdown.getFirstSelectedOption().getText());
		
		
		
		
		

	}

}
