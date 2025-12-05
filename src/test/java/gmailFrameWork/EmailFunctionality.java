package gmailFrameWork;

import java.awt.AWTException;
import java.io.IOException;

import org.testng.annotations.Test;

import pagesPackage.ComposeMailPage;
import pagesPackage.LoginPage;
import pagesPackage.SentPage;

public class EmailFunctionality extends BaseTest {

	@Test (priority = 0)
	public void WriteAnEmail() throws InterruptedException, AWTException, IOException {
		LoginPage lp = new LoginPage(driver);
		boolean verifyGmailLoggedIn = lp.loginGmail();
		soft.assertTrue(verifyGmailLoggedIn,"Gmail Logged In Successfully");
		
		ComposeMailPage cmp = new ComposeMailPage(driver);
		cmp.writeAnEmail();
		
		soft.assertAll();	
	}
	
	@Test (priority = 1)
	public void verifySentMail() throws AWTException, InterruptedException, IOException {
		SentPage sp = new SentPage(driver);
		boolean verifysentpagenavigation = sp.VerifySentPage();
		soft.assertTrue(verifysentpagenavigation,"Navigated to Sent Page Successfully");
		
		boolean validateSentMail = sp.VerifySentMail();
		soft.assertTrue(validateSentMail,"The Subject and Body of the Mail is getting displayed as expected");
		
		soft.assertAll();
		
	}
}
