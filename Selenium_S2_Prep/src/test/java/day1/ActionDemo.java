package day1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class ActionDemo {

	@Test
	public void test1() {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		WebElement merchant = driver.findElement(By.xpath("//a[text() = 'Amazon Pay on Merchants']"));
		Actions act = new Actions(driver);
		act.click(merchant).perform();
		
	}
}
