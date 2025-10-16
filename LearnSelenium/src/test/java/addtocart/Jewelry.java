package addtocart;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

import generic.base.BaseClass;
import generic.objectrepository.AddToWishList;
import generic.objectrepository.ClickJewelryPic;
import generic.objectrepository.HomePage;

public class Jewelry extends BaseClass {

	@Test
	public void createYourOwnJewlery() throws Throwable {

		String expectedResult = "Search";
		HomePage hp = new HomePage(driver);
		hp.searchBox();
		hp.searchButton();
		
		ClickJewelryPic jp = new ClickJewelryPic(driver);
		String actualResult = jp.getActualresult().getText();

		Assert.assertEquals(actualResult, expectedResult);
		Reporter.log("navigated to search page successfully", true);

		jp.jewelryPic();
		
		AddToWishList atw = new AddToWishList(driver);
		atw.textBox();

		atw.wishList();
	}

}
