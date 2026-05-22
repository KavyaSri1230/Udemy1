package Udemy.Udemy1;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class CalOffer {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");
		
		String monthNumber="6";
		String date="15";
		String year="2027";
		driver.findElement(By.cssSelector(".react-date-picker__inputGroup")).click(); //for Entering date (box)
		driver.findElement(By.cssSelector(".react-calendar__navigation__label")).click(); // for click on header year button
		driver.findElement(By.cssSelector(".react-calendar__navigation__label")).click(); //for 2nd click will get year
		driver.findElement(By.xpath("//button[text()='2027']")).click(); // year
        List<WebElement> months =driver.findElements(By.cssSelector(".react-calendar__year-view__months__month")); //will get 12 months
        months.get(Integer.parseInt(monthNumber) - 1).click(); //selecting 6th month
        driver.findElement(By.xpath("//abbr[text()='15']")).click();	//abbr[text()=15]

        }
		

	}


