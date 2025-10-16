package generic.objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Login {

	public WebDriver driver;
	public Login(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements( driver,this);
	}

	@FindBy(linkText = "Log in")
	private WebElement loginbt;

	@FindBy(id="Email")
	private WebElement emailId;

	@FindBy(id="Password")
	private WebElement pwd;
	
	@FindBy(xpath = "//input[@type='submit' and @value = 'Log in']")
	private WebElement loginButton;

	public WebElement getLoginbt() {
		return loginbt;
	}

	public WebElement getEmail() {
		return emailId;
	}

	public WebElement getPassword() {
		return pwd;
	}

	//business util
	public void loginToApp(String email,String password) {
		emailId.sendKeys(email);
		pwd.sendKeys(password);
		loginButton.click();
		

	}


}
