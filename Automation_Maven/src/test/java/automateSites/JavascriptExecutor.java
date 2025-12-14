package automateSites;

import dynamic_Code.Base_Class;

public class JavascriptExecutor extends Base_Class {

	public static void main(String[] args) throws Throwable {
	
		
		launch_browser("chrome");
		
		screenshot("TakeScreenshot", "LaunchBrowser");
		
		HitUrl("https://www.railyatri.in/");
		
		screenshot("TakeScreenshot", "HitUrl");
		
		org.openqa.selenium.JavascriptExecutor js = (org.openqa.selenium.JavascriptExecutor) driver;
		
		Thread.sleep(4000);
		js.executeScript("Window.scrollby(0,500)");
		screenshot("TakeScreenshot", "Scrolldown");
		
		Thread.sleep(4000);
		js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
		screenshot("TakeScreenshot", "Top to Bottom");
		
		Thread.sleep(4000);
		js.executeScript("Window.scrollto(0,0)");
		screenshot("TakeScreenshot", "Bottom to Top");
		
		Thread.sleep(4000);
		// to refresh
        js.executeScript("window.history.go(0)");
        screenshot("TakeScreenshot", "Refresh");
        
        Thread.sleep(4000);
        // to back
        js.executeScript("Window.history.back()");
        screenshot("TakeScreenshot", "Back");
        
        Thread.sleep(4000);
        js.executeScript("Window.history.forward()");
        screenshot("TakeScreenshot", "Forward");
        
        Thread.sleep(3000);
        driver.close();

	}

}
