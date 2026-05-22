package Udemy.Udemy1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Frames {

	public static void main(String[] args) {
		WebDriverManager.firefoxdriver().setup();
		WebDriver driver=new FirefoxDriver();
		driver.get("https://jqueryui.com/droppable/");
//		driver.switchTo().frame(0); //don't use becoz if devlpr add another frame then frame1 is in another index
		//to get the count of frames
		System.out.println(driver.findElements(By.tagName("iframe")).size()); //very imp
		driver.switchTo().frame(driver.findElement(By.cssSelector("iframe[class='demo-frame']")));
		WebElement source=driver.findElement(By.id("draggable"));//based on dragAndDrop() method,wrote source and target obj
		WebElement target=driver.findElement(By.id("droppable"));
		Actions a=new Actions(driver);
		a.dragAndDrop(source, target).build().perform();
		driver.switchTo().defaultContent(); //come back to normal window after frames operations done
		

		
		
	}

}
