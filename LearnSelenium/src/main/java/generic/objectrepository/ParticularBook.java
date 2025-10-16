package generic.objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ParticularBook {

	WebDriver driver;
	public  ParticularBook(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements( driver, this);

	}

	@FindBy(id = "add-to-cart-button-13")
	private WebElement addTocart;

	public WebElement getAddTocart() {
		return addTocart;
	}

	public void  individualBook() {
	addTocart.click();
	}

}
