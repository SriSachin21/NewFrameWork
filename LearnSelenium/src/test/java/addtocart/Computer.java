package addtocart;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

import generic.base.BaseClass;
import generic.fileutility.ExcelUtility;
import generic.objectrepository.AddComputerToCompareList;
import generic.objectrepository.DesktopPage;
import generic.objectrepository.DesktopPriceRange;
import generic.objectrepository.HomePage;

public class Computer extends BaseClass{
	
	@Test
	public void addComputerToCart() throws Throwable {
	HomePage hp = new HomePage(driver);
	hp.computer();

	DesktopPage dp = new DesktopPage(driver);
	dp.desktoplink();
	
	DesktopPriceRange pr = new DesktopPriceRange(driver);
	pr.orderby();
	
	ExcelUtility elib = new ExcelUtility();
	String expectedResult = elib.getDataFromExcelFile("Sheet2", 2, 1);
	
	String actualResult = pr.getBuildExpensiveComputer().getText();
	
	Assert.assertTrue(expectedResult.equalsIgnoreCase(actualResult));
	Reporter.log("ExpensiveComputer Selected ",true);
	pr.expensiveComputer();
	
	AddComputerToCompareList compare = new AddComputerToCompareList(driver);
	compare.compareComputer();
	}
}
