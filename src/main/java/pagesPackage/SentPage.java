package pagesPackage;

import java.awt.AWTException;
import java.io.IOException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import utilsPackage.PropFile;

public class SentPage extends BasePage {

	public SentPage(WebDriver driver) throws AWTException {
		super(driver);
	}
	
	@FindBy (xpath = "//*//a[@aria-label = 'Sent']")
	private WebElement sentTab;
	
	@FindBy (xpath = "(//table[@role = 'grid'])[2]//tbody//tr[1]//td[5]//div[@role = 'link']")
	private WebElement sentMail;
	
	@FindBy (xpath = "//div[@class = 'nH']//div[@class = 'ha']/h2")
	private WebElement subjectReceived;
	
	@FindBy (xpath = "//div[@class = 'ii gt']//div[@dir = 'ltr']")
	private WebElement bodyReceived;
	
	public boolean VerifySentPage() throws InterruptedException {
		clickUsingJavaScriptExecutor(sentTab);
		Thread.sleep(2000);
		String currentUrl = driver.getCurrentUrl();
		boolean contains = currentUrl.contains("sent");
		System.out.println(currentUrl);
		return contains;
	}
	
	public boolean VerifySentMail() throws InterruptedException, IOException {
		
		PropFile.getFile("MailData");
		
		moveToElement(sentMail);
		clickUsingJavaScriptExecutor(sentMail);
		
		moveToElement(subjectReceived);
		String receivedSubj = subjectReceived.getText();
		System.out.println(receivedSubj);
		
		moveToElement(bodyReceived);
		String receivedBody = bodyReceived.getText();
		System.out.println(receivedBody);
		
		boolean flag;
		
		if(receivedSubj.equalsIgnoreCase(PropFile.getVal("Subject")) && receivedBody.equalsIgnoreCase(PropFile.getVal("MailBody"))) 
			flag = true;
		else {
			flag = false; }
		
		Thread.sleep(2000);
		
		return flag; 
		}
		
		
	}


