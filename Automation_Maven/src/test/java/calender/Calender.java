package calender;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import dynamic_Code.Base_Class;

public class Calender extends Base_Class{

	public static void main(String[] args) {
	
		

		launch_browser("Chrome");
		
		HitUrl("https://www.irctc.co.in/nget/train-search");
		
		// calender locate
		driver.findElement(By.xpath("//button[text()=\"OK\"]")).click();
		
		WebElement calender = driver.findElement(By.xpath("(//input[@autocomplete=\"off\"])[3]"));
		
		calender.click();
		
		System.out.println("Current date is as:"+calender.getAttribute("value"));
		
		javaScriptExcutor("window.scrollBy(0,200)");
		
		// select specific date 25
		//driver.findElement(By.xpath("//a[text()=\"25\"]")).click();
		
		//inspect month_year
		
		WebElement month_year = driver.findElement(By.xpath("//div[@class=\"ui-datepicker-title ng-tns-c69-9\"]"));
		
		System.out.println("Current month and year is as:"+month_year.getText());
		
		// inspect next_arrow
		driver.findElement(By.xpath("//span[@class=\"ui-datepicker-next-icon pi pi-chevron-right ng-tns-c69-9\"]")).click();
		
	}

}
