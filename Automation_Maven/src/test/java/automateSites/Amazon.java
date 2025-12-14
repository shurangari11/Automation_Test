package automateSites;

import java.io.IOException;

import dynamic_Code.Base_Class;

public class Amazon extends Base_Class {
	

	public static void main(String[] args) throws Throwable {
		
		launch_browser("Chrome");
    // use browser Edge and Firefox
		
		HitUrl("https://www.irctc.co.in/nget/train-search");
		
		//screenshot("TakeScreenshot", "SS2");
		

         javaScriptExcutor("window.scrollby.(0,document.body.scrollhight");
		takeScreenshot("Screenshot", "TopToBottomSS1");
	}

}
