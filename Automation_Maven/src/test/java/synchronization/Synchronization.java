package synchronization;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Synchronization {

	public static void main(String[] args) {
		
		
       WebDriver driver = new ChromeDriver();
       
       driver.get("www.amazon.com");
       driver.getTitle();
       driver.getCurrentUrl();
       driver.getPageSource();
  //     driver.findElement(null);
       driver.getWindowHandle();
       driver.switchTo();
       
       // copy the url and peste get method and than launch
       
       // to maximize window we will used
       driver.manage().window().maximize();
       
       
       // implicit wait
       
       driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
       
       
       // Explicit Wait
       
   //    WebDriverWait wait = new WebDriverWait(driver, 10);
       
   //    wait.until(ExpectedConditions.visibilityOfAllElements("Locator"));
       
       
       // syntax: Fluent wait
       
   //    FluentWait<WebDriver> wait = new FluentWait<WebDriver>(driver).withTimeout(Duration.ofSeconds(20)).pollingEvery(Duration.ofSeconds(5)).ignoring(NoSuchFieldException.class);
       
       
       // thread.sleep
       
      // Thread.sleep(3000);
	}

}
