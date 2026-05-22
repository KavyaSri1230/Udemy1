package Udemy.Udemy1;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class WindowHandles {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/loginpagePractise/");
		driver.findElement(By.cssSelector(".blinkingText")).click();
		Set<String> windows=driver.getWindowHandles(); //Set date contains {parentID,ChildID}
		Iterator<String>it=windows.iterator();
		String parentId=it.next(); //string stores parent id from getwindowhandle method
		String childId=it.next(); // if we want next id 
		driver.switchTo().window(childId);//switching to childwindow
		System.out.println(driver.findElement(By.cssSelector(".im-para.red")).getText());//keep. if we get any spaces"im-para red"
		driver.findElement(By.cssSelector(".im-para.red")).getText();	
		String emailId=driver.findElement(By.cssSelector(".im-para.red")).getText().split("at")[1].trim().split(" ")[0]; //extracting emailid from a sentence
		driver.switchTo().window(parentId);//
		driver.findElement(By.id("username")).sendKeys(emailId);
		}
}
