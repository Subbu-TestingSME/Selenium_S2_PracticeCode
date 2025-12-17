package day1;

import java.util.List;
import java.util.Optional;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.DevTools;
import org.openqa.selenium.devtools.v142.network.Network;
import org.testng.annotations.Test;

import com.google.common.collect.ImmutableList;



public class NetworkInterceptionDemo {
	
	@Test
	public void requestHandling() {
		ChromeDriver driver = new ChromeDriver();
		//create the devTools object
		DevTools devTools = driver.getDevTools();
		
		//create the network session
		devTools.createSession();
		
		//turn on network tracking
		devTools.send(Network.enable(Optional.empty(),Optional.empty(),Optional.empty(),Optional.empty(),Optional.empty()));
		
		//Listens every time the browser sends an HTTP request.
		devTools.addListener(Network.requestWillBeSent(), requestSent -> {

            System.out.println("Request URL => " + requestSent.getRequest().getUrl());
            System.out.println("Request Method => " + requestSent.getRequest().getMethod());
            System.out.println("Request Headers => " + requestSent.getRequest().getHeaders().toString());
            System.out.println("------------------------------------------------------");

      });
		driver.get("https://www.ebay.com/");
		//devTools.close();
	}
	@Test
	public void responseHandling() {
		ChromeDriver driver = new ChromeDriver();
		//create the devTools object
		DevTools devTools = driver.getDevTools();			
		devTools.createSession();
		devTools.send(Network.enable(Optional.empty(),Optional.empty(),Optional.empty(),Optional.empty(),Optional.empty()));
		devTools.addListener(Network.responseReceived(), responseReceieved ->{
			System.out.println("Repsonse URL => "+ responseReceieved.getResponse().getUrl());
			System.out.println("Response Status => " + responseReceieved.getResponse().getStatus());
			System.out.println("Response Status => " + responseReceieved.getResponse().getStatusText());
            System.out.println("Response Headers => " + responseReceieved.getResponse().getHeaders().toString());
            System.out.println("Response MIME Type => " + responseReceieved.getResponse().getMimeType().toString());
            System.out.println("------------------------------------------------------");
		});
		driver.get("https://www.ebay.com/");
	}
	
	@Test
	public void blockUrl() {
		ChromeDriver driver = new ChromeDriver();
		//create the devTools object
		DevTools devTools = driver.getDevTools();			
		devTools.createSession();
		devTools.send(Network.enable(Optional.empty(),Optional.empty(),Optional.empty(),Optional.empty(),Optional.empty()));
		//devTools.send(Network.setBlockedURLs(List.of("*.css", "*.png")));
		devTools.send(Network.setBlockedURLs(ImmutableList.of("/Themes/DefaultClean/Content/images/logo.png")));
		devTools.addListener(Network.loadingFailed(), loadingFailed ->{
			System.out.println("Blocking reason is "+ loadingFailed.getBlockedReason().get());
			
		});
		driver.get("https://demowebshop.tricentis.com/");
		
	}
	

}
