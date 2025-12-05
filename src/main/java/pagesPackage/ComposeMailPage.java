package pagesPackage;

import java.awt.AWTException;
import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import utilsPackage.PropFile;

public class ComposeMailPage extends BasePage {

	public ComposeMailPage(WebDriver driver) throws AWTException {
		super(driver);
	}
	
	@FindBy (xpath = "//div[@gh= 'cm']"
			+ "")
	private WebElement composeBtn;
	
	@FindBy (xpath = "//div[@class = 'aGb RuSUmb']//input[@aria-label = 'To recipients']")
	private WebElement toAddress;
	
	@FindBy (xpath = "//div[@id = ':qa']//input[@name = 'subjectbox']")
	private WebElement subject;
	
	@FindBy (xpath = "//div[@id = ':rp']")
	private WebElement mailBody;
	
	@FindBy (xpath = "//div[text() = 'Send']")
	private WebElement sendBtn;
	
	
	
	
	public void writeAnEmail() throws InterruptedException, IOException {
		
		PropFile.getFile("MailData");
		
		clickUsingJavaScriptExecutor(composeBtn);
		
		moveToElement(toAddress);
		toAddress.sendKeys(PropFile.getVal("ToAddress"));
		
		keyBoardActionEnter();
		
		moveToElement(subject);
		subject.sendKeys(PropFile.getVal("Subject"));
		
		moveToElement(mailBody);
		mailBody.sendKeys(PropFile.getVal("MailBody"));
		
		KeyBoardActionTab();
		moveToElement(sendBtn);
		System.out.println(sendBtn.getText());
		clickUsingJavaScriptExecutor(sendBtn);
		Thread.sleep(2000);
		
		
			
	}

}
