package addtocart;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

import generic.base.BaseClass;
import generic.fileutility.ExcelUtility;
import generic.objectrepository.BooksPage;
import generic.objectrepository.HomePage;
import generic.objectrepository.ParticularBook;
import webdriverutility.WebDriverUtility;

public class AddToCartParticularBookTest extends BaseClass{

	@Test
	public void addBookToCart() throws Throwable {
		WebDriverUtility wlib = new WebDriverUtility();
		HomePage hp = new HomePage(driver);
		hp.books();
		
		//home page la iruka books ku assert panni irukan
		ExcelUtility elib = new ExcelUtility();
		String expectedData = elib.getDataFromExcelFile("Sheet1", 1, 0);
		String ActualRes = hp.getBooks().getText();
		Assert.assertTrue(expectedData.equalsIgnoreCase(ActualRes));
		Reporter.log("Navigated to books page",true);
		
		
		
		BooksPage bp = new BooksPage(driver);
		wlib.visibilityOfElement(driver, bp.getComputingandInternet());
		bp.getComputingandInternet().click();
		

//		ExcelUtility elib1 = new ExcelUtility();
//		String expectedData1 = elib1.getDataFromExcelFile("Sheet1", 3, 1);
//		String ActualRes1 = bp.getComputingandInternet().getText();
//		Assert.assertTrue(expectedData1.equalsIgnoreCase(ActualRes1));
//		Reporter.log("Navigated to getComputingandInternet page",true);
		

//		 

		ParticularBook partiBook = new ParticularBook(driver);
		wlib.visibilityOfElement(driver, partiBook.getAddTocart());
		partiBook.getAddTocart().click();
		
	}

}
