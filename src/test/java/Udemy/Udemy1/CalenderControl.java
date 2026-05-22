package Udemy.Udemy1;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class CalenderControl {

	public static void main(String[] args) throws Exception {

	
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		
//first type of calender identifying current date
		int day=15;
		driver.get(" https://www.hyrtutorials.com/p/calendar-practice.html");
	    driver.findElement(By.id("first_date_picker")).click();
	    //identify table first(write xpath) and then select date(attach xpath to table)
	    driver.findElement(By.xpath("//table[@class='ui-datepicker-calendar']//a[text()=4]")).click();
	  //  to click the date dynamically without changing the xpath,just inititializing the date
	  //  driver.findElement(By.xpath("//table[@class='ui-datepicker-calendar']//a[text()=+day+]")).click();
	    
//Second type of calender identifying current date	
	    driver.findElement(By.id("second_date_picker")).click();
	    driver.findElement(By.xpath("//table[@class='ui-datepicker-calendar']//td[not(contains(@class,'ui-datepicker-other-month'))]/a[text()=4]")).click();

//Third type of calender identifying current date	
//   	driver.get(" https://www.hyrtutorials.com/p/calendar-practice.html");
//		String targetDate="30-02-2021";//in feb total 28 days ,so it calculate and add 2 days to next month
//		SimpleDateFormat targetDateFormat = new SimpleDateFormat("dd-MM-yyyy");//SimpleDateFormat is class in java /of text foemate (Feb) give capital MM
//		targetDateFormat.setLenient(true); //if keep true ,date is calculate and shift to next month// to validating that line we use this method
//	    targetDateFormat.setLenient(false);//it will get exeption/error(unparsable) 
//	    System.out.println(formattedTargetDate);
		

		driver.get(" https://www.hyrtutorials.com/p/calendar-practice.html");
		
		String targetDate="30-02-2021";
		
	    try {
	    	SimpleDateFormat targetDateFormat = new SimpleDateFormat("dd-MM-yyyy"); 
		    targetDateFormat.setLenient(false);
			Date formattedTargetDate =targetDateFormat.parse(targetDate);
		} catch (ParseException e) {
			throw new Exception("Invalid date is provided,please check the input date!");
		}
		//System.out.println(formattedTargetDate);
	    
				
		
	}

}
