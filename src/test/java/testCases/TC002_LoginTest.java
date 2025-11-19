package testCases;



import org.testng.Assert;
import org.testng.annotations.Test;

import pageObject.HomePage;
import pageObject.LoginPage;
import pageObject.MyAccountPage;
import testBase.BaseClass;

public class TC002_LoginTest extends BaseClass{
	
	@Test(groups={"Sanity","Master"})
	public void verify_login()
	{
	logger.info("*******Starting TC_002_LoginTest");
	try
	{
	HomePage hp = new HomePage(driver);
	hp.clickMyAccount();
	hp.clickLogin();
	
	LoginPage lp = new LoginPage(driver);
	lp.getTxtEmail().sendKeys(p.getProperty("email"));
	lp.getTxtPassword().sendKeys(p.getProperty("password"));
	lp.getBtnLogin().click();
	
	MyAccountPage macc = new MyAccountPage(driver);
	
	boolean targetRage=macc.isMyAccountPageExists();
	macc.getLogout().click();
	
	Assert.assertTrue(targetRage);
	}
	catch (Exception e) {
		Assert.fail();
	}
	
	

	
	}

}
