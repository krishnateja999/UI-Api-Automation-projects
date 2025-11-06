package com.labcorp.Base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;


public class Drivers {
	
	public static WebDriver w;

    
	public static void BrowserSetup() {
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--start-maximized"); // Ensure proper launch
        options.addArguments("--disable-notifications"); // Disable popups
        options.addArguments("--window-size=1920,1080");
        options.addArguments("--disable-popup-blocking");
        
		switch ("chrome") {
		case "chrome":
			 
			 w = new ChromeDriver(options);
			break;
			
		case "firefox":	
			w = new FirefoxDriver(); 
			break;
			
		case "edge":
			w = new EdgeDriver();
			break;
			
		default:
			w = new ChromeDriver(options);
			break;
		}
		w.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
		w.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		w.manage().deleteAllCookies();
		
	}
	

	public static void BrowserQuit() {
		w.quit();
	}

}
