package generic.objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ClickJewelryPic {
	
	
	
	WebDriver Driver;
	public ClickJewelryPic(WebDriver driver) {
		this.Driver = driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(xpath = "//a[text()='Create Your Own Jewelry']")
	private WebElement jewelryPic;
	
	public WebElement getJewelryPic() {
		return jewelryPic;
	}
	@FindBy(xpath = "//h1[.='Search']")
	private WebElement actualresult;
	
	public WebElement getActualresult(){
		return actualresult;
	}
	
	
	public void jewelryPic() {
	jewelryPic.click();
	}
	
	

}
