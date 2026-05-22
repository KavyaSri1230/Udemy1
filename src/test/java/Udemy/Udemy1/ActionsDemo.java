package Udemy.Udemy1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ActionsDemo {

	public static void main(String[] args) {

				WebDriverManager.chromedriver().setup();
				WebDriver driver = new ChromeDriver();
				driver.manage().window().maximize();
				driver.get("https://www.amazon.in/");
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
				Actions a=new Actions (driver);
				WebElement move=(driver.findElement(By.id("nav-link-accountList")));
				a.moveToElement(move).build().perform();
				//a.moveToElement(driver.findElement(By.id("twotabsearchtextbox"))).click().keyDown(Keys.SHIFT).sendKeys("hello");
				WebElement search=(driver.findElement(By.id("twotabsearchtextbox")));
				a.moveToElement(search).click().keyDown(Keys.SHIFT).sendKeys("hello");
				//a.moveToElement(search).click().keyDown(Keys.SHIFT).sendKeys("hello").doubleClick().build().perform();//click on shift for captal
				a.moveToElement(search).doubleClick().build().perform();//double click for select 
				a.moveToElement(move).contextClick().build().perform();
				
				
				

			}

}



