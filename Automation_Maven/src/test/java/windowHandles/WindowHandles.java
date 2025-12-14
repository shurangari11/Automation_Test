package windowHandles;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;

import dynamic_Code.Base_Class;

public class WindowHandles extends Base_Class {

	public static void main(String[] args) throws Throwable {
	
		launch_browser("Chrome");
		
		HitUrl("https://www.naukri.com/");
		
       javaScriptExcutor("window.scrollBy(0,document.body.scrollHeight)\r\n");
       
       Thread.sleep(3000);
       driver.findElement(By.xpath("//a[text()=\"About us\"]")).click();
       
       Set<String> window_id = driver.getWindowHandles();
       
       Iterator<String> id = window_id.iterator();
       
       String parent_id = id.next();
       
       System.out.println("parent id is as:"+parent_id);
       
       String child_id = id.next();
       
       System.out.println("child id :"+child_id);
       
       // switch driver from parent window to chlid window
       driver.switchTo().window(child_id);
       driver.findElement(By.xpath("//a[text()=\"BUSINESSES\"]")).click();
       
       // need to switch driver form child to parent
       driver.switchTo().window(parent_id);
       driver.findElement(By.xpath("//a[text()=\"Careers\"]")).click();
	}

}
