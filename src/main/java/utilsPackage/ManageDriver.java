package utilsPackage;

import java.util.Arrays;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ManageDriver {
	
	public WebDriver driver;
	
	public WebDriver getDriver(String Browser) {
		if (driver == null) {
			switch (Browser.toLowerCase()) {
			case ("chrome"):
			WebDriverManager.chromedriver().setup();
			ChromeOptions options = new ChromeOptions();
			options.setExperimentalOption("excludeSwitches", Arrays.asList("enable-automation"));
			options.setExperimentalOption("useAutomationExtension", false);
			options.addArguments("--disable-blink-features=AutomationControlled");
			driver = new ChromeDriver(options);
			((JavascriptExecutor) driver).executeScript(
			  "Object.defineProperty(navigator, 'webdriver', {get: () => undefined})"
			);
				break;
			case ("edge"):
				WebDriverManager.edgedriver().setup();
				driver = new EdgeDriver();
				break;
			case ("firefox"):
				WebDriverManager.firefoxdriver().setup();
				driver = new FirefoxDriver();
				break;
			default:
				WebDriverManager.chromedriver().setup();
				driver = new ChromeDriver();
			}	
		}
		return driver;
	}
	
	
	public void closeDriver() {
		driver.close();
	}
	
	public void quitDriver() {
		driver.quit();
	}
	

}
