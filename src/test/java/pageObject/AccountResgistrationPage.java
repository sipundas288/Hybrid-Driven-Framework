package pageObject;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountResgistrationPage extends BasePage {
	
	public AccountResgistrationPage(WebDriver driver) {
		super(driver);
		
	}
	@FindBy(id = "input-firstname")
	WebElement txtFirstName;
	@FindBy(id = "input-lastname")
	WebElement txtLastName;
	@FindBy(id = "input-email")
	WebElement txtEmail;
	@FindBy(id = "input-telephone")
	WebElement txtTelephone;
	@FindBy(id = "input-password")
	WebElement txtPassword;
	@FindBy(id = "input-confirm")
	WebElement txtPasswordConfirm;
	@FindBy(name = "agree")
	WebElement checkPolicy;
	@FindBy(xpath = "//input[@type='submit']")
	WebElement btnContinue;
	@FindBy(xpath = "//h1[normalize-space()='Your Account Has Been Created!']")
	WebElement msgConfirmation;
	
	
	public WebElement getTxtFirstName() {
		return txtFirstName;
	}
	public WebElement getTxtLastName() {
		return txtLastName;
	}
	public WebElement getTxtEmail() {
		return txtEmail;
	}
	public WebElement getTxtTelephone() {
		return txtTelephone;
	}
	public WebElement getTxtPassword() {
		return txtPassword;
	}
	public WebElement getTxtPasswordConfirm() {
		return txtPasswordConfirm;
	}
	public WebElement getCheckPolicy() {
		return checkPolicy;
	}
	public WebElement getBtnContinue() {
		return btnContinue;
	}
	public String getMsgConfirmation() {
		try {
			return (msgConfirmation.getText());
		} catch (Exception e) {
			
			return(e.getMessage());
		}
		
		
		
	}
	
	
	
	
}
