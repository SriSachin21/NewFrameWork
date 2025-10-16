package generic.objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AddToWishList {
	
	WebDriver Driver;
	public AddToWishList(WebDriver driver) {
		this.Driver = driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(xpath ="//input[@class='textbox']")
	private WebElement textBox;
	
	@FindBy(xpath = "//input[@value='Add to wishlist']")
	private WebElement wishList;
	
	
	public WebElement getTextBox() {
		return textBox;
	}
	
	public WebElement getWishList() {
		return wishList;
	}

	public void textBox() {
		textBox.sendKeys("15");
	}
	
	public void wishList() {
		wishList.click();
	}

}
