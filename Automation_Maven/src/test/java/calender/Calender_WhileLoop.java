package calender;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import dynamic_Code.Base_Class;

public class Calender_WhileLoop extends Base_Class {

	public static void main(String[] args) {
		  
		
       launch_browser("Chrome");
       
       HitUrl("https://www.irctc.co.in/nget/train-search");
       
     	driver.findElement(By.xpath("//button[text()=\"OK\"]")).click();

     	
	WebElement calender = driver.findElement(By.xpath("(//input[@autocomplete=\"off\"])[3]"));
		
		calender.click();
			
		javaScriptExcutor("window.scrollBy(0,200)");
		
		
		while(true) {
			
		 String month_year = driver.findElement(By.xpath("//div[@class=\"ui-datepicker-title ng-tns-c69-9\"]")).getText();
			
		 System.out.println("The current month_year is as:"+month_year);
		 
			if (!(month_year.equalsIgnoreCase("February2026"))) {
				
				driver.findElement(By.xpath("//span[@class=\"ui-datepicker-next-icon pi pi-chevron-right ng-tns-c69-9\"]")).click();
						
				
				
			}else {
				
				break;
			}
		}
		
		   driver.findElement(By.xpath("//a[text()=\"15\"]")).click();
	}

}
