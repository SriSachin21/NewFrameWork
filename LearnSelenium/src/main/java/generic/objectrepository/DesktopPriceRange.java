package generic.objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import webdriverutility.WebDriverUtility;

public class DesktopPriceRange {

	
	WebDriver driver;
	public DesktopPriceRange(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id = "products-orderby")
	private WebElement orderby;
	
	@FindBy(xpath = "//a[text()='Build your own expensive computer']")
	private WebElement buildExpensiveComputer;
	
	

	public WebElement getOrderby() {
		return orderby;
	}
	
	public WebElement getBuildExpensiveComputer() {
		return buildExpensiveComputer;
	}

	public void orderby() {
		WebDriverUtility wlib = new WebDriverUtility();
		wlib.dropDown(orderby,"Price: Low to High");
	}
	
	public void expensiveComputer() {
		buildExpensiveComputer.click();
		
	}
	
	
}
