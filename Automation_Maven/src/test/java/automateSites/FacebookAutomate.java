package automateSites;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FacebookAutomate {

	public static void main(String[] args) throws Throwable {
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://www.facebook.com/");
		
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		WebElement email = driver.findElement(By.cssSelector("input#email"));

		email.click();
		email.sendKeys("shubham1997");
		Thread.sleep(3000);
	//	email.clear();
		
	//	email.sendKeys("shu1507");
		
		WebElement pass = driver.findElement(By.xpath("//input[@type=\"password\"]"));
		
		pass.click();
		pass.sendKeys("150715");
		
		//driver.findElement(By.xpath("//div[@class=\"_6luy _55r1 _1kbt _9nyh\"]")).click();
		
		
		WebElement login = driver.findElement(By.xpath("//button[@name=\"login\"]"));
		
		System.out.println("the text present on login button is as:"+login.getText());
		
		System.out.println("the text entered is as:"+email.getAttribute("value"));
		
		// we will get value of attribute
		System.out.println("value is as:"+email.getAttribute("id"));
		System.out.println("the x cordinate of :"+login.getLocation().x);
		System.out.println("the y cordinate of :"+login.getLocation().y);
		System.out.println("size of login button is as"+login.getSize());
		
		System.out.println("Tagname of login is as:"+login.getTagName());
		
		System.out.println("login button is displayed as:"+login.isDisplayed());
		
		System.out.println("login button is selected as:"+login.isSelected());
		
		System.out.println("login button is enabled as:"+login.isEnabled());
		
		driver.navigate().refresh();
		
		driver.navigate().back();
		
		driver.navigate().forward();
		
		driver.close();
		
	}

}
