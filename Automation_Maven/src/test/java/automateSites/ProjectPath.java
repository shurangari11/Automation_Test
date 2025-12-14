package automateSites;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;

import dynamic_Code.Base_Class;

public class ProjectPath extends Base_Class {

	public static void main(String[] args) throws IOException {
	
		
		String projectpath = System.getProperty("user.dir");
		
	//	System.out.println(projectpath);
		
		
	 launch_browser("Chrome");
	 
	TakesScreenshot ts1 = (TakesScreenshot) driver;
		
		File source1 = ts1.getScreenshotAs(OutputType.FILE);
		
		//folder path = "\\foldername\\screenshotname.png"
		
		File target1 = new File(projectpath+"\\TakeScreenShot\\SS1.png");
		
		FileHandler.copy(source1, target1);

	}

}
