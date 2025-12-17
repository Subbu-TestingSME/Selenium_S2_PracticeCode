package day1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;
import org.testng.annotations.Test;

public class RelativeLocatorDemo {
	
	@Test
	public void test1() {
		WebDriver driver = new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		WebElement searchBox = driver.findElement(By.id("small-searchterms"));
		searchBox.sendKeys("desktop");
		//WebElement submitBtn = driver.findElement(By.xpath("//input[@type = 'submit']"));
		//WebElement submitBtn = driver.findElement(RelativeLocator.with(By.tagName("input")).toRightOf(searchBox));
		WebElement submitBtn = driver.findElement(RelativeLocator.with(By.tagName("input")).near(searchBox, 100));
		//WebElement submitBtn = driver.findElement(RelativeLocator.with(By.tagName("input")).straightRightOf(searchBox));
		submitBtn.click();
		WebElement computer = driver.findElement(By.partialLinkText("Computers"));
		WebElement electronics = driver.findElement(RelativeLocator.with(By.tagName("a")).below(computer));
		electronics.click();
	}

}
