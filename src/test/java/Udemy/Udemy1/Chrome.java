package Udemy.Udemy1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Chrome {

	public static void main(String[] args) throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));//waiting to show objects on page
		driver.get("https://rahulshettyacademy.com/locatorspractice/");
		driver.findElement(By.id("inputUsername")).sendKeys("kavya");
		driver.findElement(By.name("inputPassword")).sendKeys("Sri");
		driver.findElement(By.className("signInBtn")).click();
		System.out.println(driver.findElement(By.cssSelector("p.error")).getText()); 
		driver.findElement(By.linkText("Forgot your password?")).click();
		Thread.sleep(1000);//when the application is in changing state from one view to another,wil get error, need to wait
		driver.findElement(By.xpath("//input[@placeholder='Name']")).sendKeys("Kavya");////xpath customized
		driver.findElement(By.cssSelector("input[placeholder='Email']")).sendKeys("kavya@gmail.com");//css customized
		driver.findElement(By.xpath("//input[@type='text'][2]")).clear();//xpath index
		driver.findElement(By.cssSelector("input[type='text']:nth-child(3)")).sendKeys("kavya@gmail.com");//css index
		System.out.println(driver.findElement(By.xpath("//form/h2")).getText());//parent to child
		driver.findElement(By.xpath("//form/input[3]")).sendKeys("09876567987");//parent to child using index
		driver.findElement(By.cssSelector(".reset-pwd-btn")).click();//Css using classname
		driver.findElement(By.xpath("//div[@class='forgot-pwd-btn-conainer']/button[1]")).click();//all combos like parent to child,customized xpath and indexing
		
		Thread.sleep(1000);//application is in changing state
		driver.findElement(By.cssSelector("#inputUsername")).sendKeys("rahul"); //Css by using id
		driver.findElement(By.cssSelector("input[type*='pass']")).sendKeys("rahulshettyacademy");//regular exp Css
		driver.findElement(By.id("chkboxOne")).click();
		driver.findElement(By.xpath("//button[contains(@class,'submit')]")).click();//regular expression xpath
		
		
	}

}
