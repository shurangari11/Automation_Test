package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locators {

	public static void main(String[] args) {
		
		// Locators
		
		// id 
		// name
		// classname
		// linktext
		// partiallinktext
		// css selector
		// xpath
		// tagname
		
		
		WebDriver driver = new ChromeDriver();
		
		// id
		
		driver.findElement(By.id("a-page"));
		
		// name
		
		driver.findElement(By.name("google-site-verification"));
		
		// classname
		
		driver.findElement(By.className("nav-assistant-links-container"));
		
		// linktext
		
		driver.findElement(By.linkText("https://m.media-amazon.com/images/I/21JUixRvUdL._RC|51q5QFeXw2L.css_.css?AUIClients/AmazonUI"));
		
		// partiallinktext
		
		driver.findElement(By.partialLinkText("https://m.media-amazon.com/images/I/21JUixRvUdL._"));
		
		// tagname
		
		driver.findElement(By.tagName("a"));
		
		// css selector : cascading style sheet
		
		// 1) tagname and id_value
		//  tagname#id_value
		
		driver.findElement(By.cssSelector("nav#shortcut-menu"));
		
		// 2) tagname and valueofclass
		// tagname.value of class -------spaces remove----by dot
		
		driver.findElement(By.cssSelector("div.a-carousel-col.a-carouse-right.celwidget"));
		
		// 3)tagname and attribute
		
		// tagname[attribute="value"]
		
		driver.findElement(By.cssSelector("gw-desktop-hero-left-cel"));
		
		// 4) tagname and multiple attribute
		// tagname [attribute1 = "value1"] [attribute2 = "value"]
		
		driver.findElement(By.cssSelector(""));
		
		// 5) contains : declear in star *
		// tagname[attribute* = "value"]
		
		driver.findElement(By.cssSelector("input[id*=\"glowDestinationType\"]"));
		
		// 6) Startswith : ^
		// tagname [attribute ^="value"
		
		driver.findElement(By.cssSelector("input[value^=\"IP2LO\"]"));
		
		// 7) endswith : $
		// tagname [attribute $="value"
		
		driver.findElement(By.cssSelector("input[value$=\"TION\"]"));
		
		// 8) pseudoclass----css selector---dropdown and if we have parent and child combination
		
		
		// a) first - child 
		// syntax ; [parentAttribute = "valueofparentAttribute"] : first-child
		
		driver.findElement(By.cssSelector("select[aria-describedby=\"searchDropdownDescription\"] :first-child"));
		
		// b) last-child
		// [parentAttribute = "valueofparentAttribute"] : first-child
		
		driver.findElement(By.cssSelector("select[aria-describedby=\"searchDropdownDescription\"] :last-child"));
		
		// c) nth-child
		// parentTagname [parentAttribute = "valueofparentAttribute"] : nth-child(9)
		// number : value of specific dropdown
		
		driver.findElement(By.cssSelector("select[aria-describedby=\"searchDropdownDescription\"] :nth-child(9)"));
		
		// d) nth-last-child (n)
		// parentTagname [parentAttribute = "valueofparentAttribute"] : nth-last-child(9)
		
		driver.findElement(By.cssSelector("select[aria-describedby=\"searchDropdownDescription\"] :nth-last-child(4)"));
		
		
		// 7) Xpath : xml
		
		// type
	   // 1) absolute xpath :
		
	//	/html/body/div[1]/header/div/div[6]/div[2]/div/div/ul/li[7]/div/a
		
		// tagname and attribute---syntax---//tagname[@attribute='value"]
		// note: (//script[@type="text/javascript"])[3]
		
		// 2) tagname and multiple attribute---syntax---//tagname[@attribute1='value"] [@attribute2="value2"]
		
		
		driver.findElement(By.xpath("//div[@class=\"navLeftFooter nav-sprite-v1\"][@id=\"navFooter\"]"));
		
		// 3) tagname and multiple attribute with and ---syntax---//tagname[@attribute1='value" and @attribute2="value2"]
		
		// with And : add and
		driver.findElement(By.xpath("//div[@class=\"navLeftFooter nav-sprite-v1\"and@id=\"navFooter\"]"));
		
		// with Or : add Or
		driver.findElement(By.xpath("//div[@class=\"navLeftFooter nav-sprite-v1\"or@id=\"navFooter\"]"));
		
		
		// 4) contains---syntax : //tagname [contains(@attribute,"value")]
		
		driver.findElement(By.xpath("//nav[contains(@role,\"navigation\")]"));
		
		// 5) starts-with--syntax : // tagname[starts-with(@attribute,"value")]
		
		driver.findElement(By.xpath("//nav[starts-with(@role,\"navigat\")]"));
		
		// 6) text : stntax :---// tagname[text()="textpresent"]
		
		driver.findElement(By.xpath("//a[text()=\"Today's Deals\"]"));
		
		// 7) xpath : parent and child relationship
		
		// syntax: //parenttagname[@parentAttribute="value"]//child[@childTagnameAttribute="value"]
		
		driver.findElement(By.xpath("//select[@aria-describedby=\"searchDropdownDescription\"]//option[@selected=\"selected\"]"));
		
		// 8) current node or self node or parentchildtagname or childtagname
		// tagname[@attribute="value"]//self::currentTagname
		
		driver.findElement(By.xpath("//option[@value=\"search-alias=amazon-devices\"]//self::option"));
		
		// 9) select parent node from child
		
		// syntax: childtagname[@childattribute="value"]//parent::parentTagname
		
		driver.findElement(By.xpath("//option[@value=\"search-alias=aps\"]//parent::select"));
		
		// 10) select child node from parent
		
		// syntax : // parenttagname[@parentAttribute="value"]//child::childtagname
		
		driver.findElement(By.xpath("(//select[@id=\"searchDropdownBox\"]//child::option)[45]"));
		// number addd concept
		

	}

}
