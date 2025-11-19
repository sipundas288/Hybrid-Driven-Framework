package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage extends BasePage{
	
	public HomePage(WebDriver driver) {
		super(driver);
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//span[text()='My Account']")
	WebElement lnMyAccount;
	@FindBy(xpath = "//a[text()='Register']")
	WebElement lnRegistration;
	@FindBy(linkText = "Login")
	WebElement lnLogin;
	
	public void clickLogin()
	{
		lnLogin.click();
	}
	public void clickMyAccount()
	{
		lnMyAccount.click();
	}
	public void clickRegister()
	{
		lnRegistration.click();
	}
	

}
