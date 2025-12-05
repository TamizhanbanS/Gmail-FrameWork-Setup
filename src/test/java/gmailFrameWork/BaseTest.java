package gmailFrameWork;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.asserts.SoftAssert;

import utilsPackage.ManageDriver;

public class BaseTest {
	
	protected WebDriver driver;
	String url = "https://mail.google.com/";
	
	ManageDriver dr = new ManageDriver();
	SoftAssert soft = new SoftAssert();
	
	@Parameters({"url"})
	@BeforeMethod
	public void setup(@Optional String url) {
		driver = dr.getDriver("chrome");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get(url);
	}
	
	@AfterTest
	public void teardown() {
		dr.closeDriver();
	}
}
