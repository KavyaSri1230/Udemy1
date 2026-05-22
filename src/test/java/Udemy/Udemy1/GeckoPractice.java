package Udemy.Udemy1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class GeckoPractice {

	public static void main(String[] args) {
		WebDriverManager.edgedriver().setup();
		WebDriver driver=new EdgeDriver();
	    driver.get("https://www.flipkart.com/");
		System.out.println(driver.getTitle());
		driver.close();

	}

}
