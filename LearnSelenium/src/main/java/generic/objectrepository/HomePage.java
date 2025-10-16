package generic.objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	WebDriver driver;
	public HomePage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements( driver, this);

	}

	@FindBy(linkText = "Log out")
	private WebElement logoutlink;

	@FindBy(partialLinkText ="Books")
	private WebElement books;
	
	@FindBy(partialLinkText = "Computers")
	private WebElement computer;
	
	@FindBy(id = "small-searchterms")
	private WebElement searchBox;

	@FindBy(xpath = "//input[@value='Search']")
	private WebElement searchButton;
	
	public WebElement getSearchButton() {
		return searchButton;
	}

	public WebElement getLogoutlink() {
		return logoutlink;
	}

	public WebElement getBooks() {
		return books;
	}

	public WebElement getComputer() {
		return computer;
	}
	
	public WebDriver getDriver() {
		return driver;
	}
	
	public WebElement getSearchBox() {
		return searchBox;
	}

	//business util
	public void books() {
		books.click();
	}
	
	public void computer() {
		computer.click();
	}
	
	public void searchBox() {
		searchBox.click();
		searchBox.sendKeys("Create Your Own Jewelry");
	}

	public void searchButton() {
		searchButton.click();
	}
	
	public void logOut() {
		logoutlink.click();
	}
	
}
