package day1;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class CookieHandling {
	
	@Test
	public void test() {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.ebay.com/");
		//To add cookie
		Cookie newCookie = new Cookie("TesterName", "Suji");
		driver.manage().addCookie(newCookie);
		
		Set<Cookie> cookies = driver.manage().getCookies();
		System.out.println("added cookie : "+ driver.manage().getCookieNamed("TesterName"));
		Iterator<Cookie> itr = cookies.iterator();
//		while(itr.hasNext()) {
//			Cookie cookie = itr.next();
//			System.out.println("Name of the cookie :"+cookie.getName());
//			System.out.println("Value of the cookie :"+cookie.getValue());
//			System.out.println("Domain of the cookie :"+cookie.getDomain());
//			System.out.println("Path of the cookie :"+cookie.getPath());
//			System.out.println("Expiry of the cookie :"+cookie.getExpiry());
//			System.out.println("****************************************");
//		}
//		
		//deleteCookie
		//driver.manage().deleteCookieNamed("TesterName");
		driver.manage().deleteAllCookies(); //delete only regular cookies
//		while(itr.hasNext()) {
//			Cookie ck = itr.next();
//			if(ck.getName().equalsIgnoreCase("TesterName")) {
//				driver.manage().deleteCookie(ck);
//			}
//		}
		
		Set<Cookie> cookies2 = driver.manage().getCookies();
		
		Iterator<Cookie> itr2 = cookies2.iterator();
		while(itr2.hasNext()) {
			Cookie cookie = itr2.next();
			System.out.println("Name of the cookie :"+cookie.getName());
			System.out.println("Value of the cookie :"+cookie.getValue());
			System.out.println("Domain of the cookie :"+cookie.getDomain());
			System.out.println("Path of the cookie :"+cookie.getPath());
			System.out.println("Expiry of the cookie :"+cookie.getExpiry());
			System.out.println("****************************************");
		}
		
	}

}
