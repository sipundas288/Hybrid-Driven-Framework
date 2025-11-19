package testCases;


import org.testng.Assert;
import org.testng.annotations.Test;

import pageObject.AccountResgistrationPage;
import pageObject.HomePage;
import testBase.BaseClass;


public class TC001_AccountRegistrationTest extends BaseClass {

	
  
	@Test(groups={"Regression","Master"})
	public void verify_account_registration()
	{
		logger.info("*******Starting TC001_AccountRegistrationTest*******");
		
		try
		{
		HomePage hp =new HomePage(driver);
		hp.clickMyAccount();
		logger.info("Clicked on MyAccount Link");
		hp.clickRegister();
		logger.info("Clicked on Register Link");
		
		AccountResgistrationPage regpage = new AccountResgistrationPage(driver);
		
		logger.info("Providing customer details.....");
		regpage.getTxtFirstName().sendKeys(randomeString().toUpperCase());
		regpage.getTxtLastName().sendKeys(randomeString().toUpperCase());
		regpage.getTxtEmail().sendKeys(randomeString()+"@gmail.com");
		regpage.getTxtTelephone().sendKeys(randomeNumber());
		
		String password=randomAlphaNumeric();
		System.out.println(password);
		
		regpage.getTxtPassword().sendKeys(password);
		regpage.getTxtPasswordConfirm().sendKeys(password);
		
		regpage.getCheckPolicy().click();
		regpage.getBtnContinue().click();
		
		logger.info("Validating expected message.....");
		String confmsg=regpage.getMsgConfirmation();
		if(confmsg.equals("Your Account Has Been Created!"))
		{
			Assert.assertTrue(true);
		}
		else
		{
			logger.error("Test faild..");
			logger.debug("Debug logs...");
			Assert.assertTrue(false);
		}
		//Assert.assertEquals(confmsg, "Your Account Has Been Created!");
	}
		catch (Exception e) {
			
			Assert.fail();
		}
		
		logger.info("*****Finished TC001_AccountRegistrationTest****");
	
			
	}
}
