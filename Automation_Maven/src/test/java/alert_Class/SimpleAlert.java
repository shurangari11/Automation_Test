package alert_Class;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import dynamic_Code.Base_Class;

public class SimpleAlert extends Base_Class {

	public static void main(String[] args) throws Throwable {
	
		
		launch_browser("Chrome");
		
		HitUrl("https://demo.automationtesting.in/Alerts.html");
		
		driver.findElement(By.xpath("//button[@class=\"btn btn-danger\"]")).click();
		
		Alert SA = driver.switchTo().alert();
        Thread.sleep(3000);
		SA.accept();
		
		System.out.println(SA.getText());
		// NoAlertPresentException
		
		System.out.println("--------------Confirmation Alert------------------------");
		
		driver.findElement(By.xpath("//a[text()=\"Alert with OK & Cancel \"]  ")).click();
		
		driver.findElement(By.xpath("//button[text()=\"click the button to display a confirm box \"]")).click();
		
		Alert CA = driver.switchTo().alert();
		Thread.sleep(3000);
		//CA.accept();
		CA.dismiss();
		WebElement text = driver.findElement(By.cssSelector("p#demo"));
		System.out.println("The text present is as:"+text.getText());

		
		System.out.println("--------------------");
		
		driver.findElement(By.xpath("(//a[@data-toggle=\"tab\"])[3]")).click();
		driver.findElement(By.xpath("//button[@class=\"btn btn-info\"]")).click();
		
		Alert PA = driver.switchTo().alert();
		Thread.sleep(3000);
		PA.sendKeys("STP Infotech");
		PA.accept();
		
		WebElement tx1 = driver.findElement(By.xpath("//p[@id=\"demo1\"]"));
		
		//System.out.println(tx1.getText());
		//System.out.println(tx1.getAttribute("value"));
		//  PA.dismiss();
	}

}
