package generic.objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DesktopPage {
	
	WebDriver driver;
	public DesktopPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(partialLinkText = "Desktops")
	private WebElement desktoplink;
	
	public WebElement getDesktoplink() {
		return desktoplink;
	}

	//business util
	public void desktoplink() {
		desktoplink.click();
	}

}
