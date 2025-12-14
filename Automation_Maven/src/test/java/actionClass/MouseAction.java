package actionClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import dynamic_Code.Base_Class;

public class MouseAction extends Base_Class {

	public static void main(String[] args) {
	
		launch_browser("Chrome");
		
		HitUrl("https://www.railyatri.in/");
		
		Actions act = new Actions(driver);
		
		WebElement Ts = driver.findElement(By.cssSelector("input#pnrField"));
		
	//	act.moveToElement(Ts).click().build().perform();
	//	act.moveToElement(Ts).contextClick().build().perform();
		act.moveToElement(Ts).click().sendKeys("150715").doubleClick().build().perform();

	}

}
