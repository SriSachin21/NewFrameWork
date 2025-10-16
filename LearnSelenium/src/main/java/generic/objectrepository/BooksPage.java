package generic.objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class BooksPage {
	WebDriver driver;
	public  BooksPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements( driver, this);

	}

	@FindBy(linkText = "Computing and Internet")
	private WebElement ComputingandInternet;

	public WebElement getComputingandInternet() {
		return ComputingandInternet;
	}

	//business util
	public void books() {

		ComputingandInternet.click();
	}

}
