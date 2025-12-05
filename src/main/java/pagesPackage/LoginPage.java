package pagesPackage;

import java.awt.AWTException;
import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import utilsPackage.PropFile;

public class LoginPage extends BasePage {

	public LoginPage(WebDriver driver) throws AWTException {
		super(driver);
	}
	
	@FindBy (xpath = "(//a[@data-g-action = 'sign in']//span[text() = 'Sign in'])[2]")
	public WebElement signInbtn;
	
	@FindBy (xpath = "//input[@type = 'email']")
	public WebElement emailField;
	
	@FindBy (xpath = "//div[@class = 'TNTaPb']//button[@type = 'button']//span")
	public WebElement nextBtn;
	
	@FindBy (xpath = "//input[@type = 'password']")
	public WebElement passwordField;
	
	
	public boolean loginGmail() throws InterruptedException,IOException {
		
	//	if (signInbtn.isDisplayed()) {
	//		clickUsingJavaScriptExecutor(signInbtn);
	//	}
		PropFile.getFile("UserCredentials");
		
		System.out.println(PropFile.getVal("UserName"));
		
		emailField.sendKeys(PropFile.getVal("UserName"));
		waitToClick(nextBtn);
		Thread.sleep(5000);
		moveToElementJavaScriptExecutor(passwordField);
		passwordField.sendKeys(PropFile.getVal("PassWord"));
		waitToClick(nextBtn);
		Thread.sleep(5000);
		String currentUrl = driver.getCurrentUrl();
		boolean contains = currentUrl.contains("inbox");
		
		return contains;
	}
	

}
