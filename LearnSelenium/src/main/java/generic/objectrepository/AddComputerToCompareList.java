package generic.objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AddComputerToCompareList {
	
	WebDriver driver = null;
	public AddComputerToCompareList(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//input[@value='Add to compare list']")
	private WebElement compareComputer;
	
	
	public WebElement getCompareComputer() {
		return compareComputer;
	}
	
	public void compareComputer() {
		compareComputer.click();
	}
	

}
