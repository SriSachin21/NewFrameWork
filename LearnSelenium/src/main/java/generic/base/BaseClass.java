package generic.base;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import generic.fileutility.PropertyFile;
import generic.objectrepository.HomePage;
import generic.objectrepository.Login;
import webdriverutility.WebDriverUtility;

public class BaseClass {

	public WebDriver driver = null;

	public PropertyFile pLib = new PropertyFile();
	public WebDriverUtility wLib = new WebDriverUtility();

	@BeforeClass
	public void ConfigBC() throws IOException {
		String BROWSER = pLib.getDataFromPropertyFile("browser");

		if (BROWSER.equals("chrome")) {
			driver = new ChromeDriver();
		}else if(BROWSER.equals("edge")) {
			driver = new EdgeDriver();
		}
		String URL = pLib.getDataFromPropertyFile("url");
		driver.get(URL);
		wLib.maximize(driver);
		wLib.waitForPageLoad(driver);
	}

	@BeforeMethod
	public void ConfigBM() throws IOException {
		
		Login lp = new Login(driver);
		lp.getLoginbt().click();
		String EMAIL = pLib.getDataFromPropertyFile("email");
		String PASSWORD = pLib.getDataFromPropertyFile("password");
		lp.loginToApp(EMAIL, PASSWORD);
	}

	@AfterMethod
	public void configAM() {
		HomePage hp = new HomePage(driver);
		hp.logOut();

	}
	@AfterClass
	public void configAC() {
		driver.quit();
	}

}
