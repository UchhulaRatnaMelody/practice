package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class signUpPage {
	WebDriver driver;

	public signUpPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id = "sign-username")
	private WebElement signUserNameTF;
	
	@FindBy(id = "sign-password")
	private WebElement signPasswordTF;
	
	@FindBy(xpath = "//div[@id='signInModal']//button[@type='button'][normalize-space()='Close']")
	private WebElement signCancelBtn;
	
	@FindBy(xpath = "//button[normalize-space()='Sign up']")
	private WebElement signUpBtn;

	public WebElement getSignUserNameTF() {
		return signUserNameTF;
	}

	public void setSignUserNameTF(WebElement signUserNameTF) {
		this.signUserNameTF = signUserNameTF;
	}

	public WebElement getSignPasswordTF() {
		return signPasswordTF;
	}

	public void setSignPasswordTF(WebElement signPasswordTF) {
		this.signPasswordTF = signPasswordTF;
	}

	public WebElement getSignCancelBtn() {
		return signCancelBtn;
	}

	public void setSignCancelBtn(WebElement signCancelBtn) {
		this.signCancelBtn = signCancelBtn;
	}

	public WebElement getSignUpBtn() {
		return signUpBtn;
	}

	public void setSignUpBtn(WebElement signUpBtn) {
		this.signUpBtn = signUpBtn;
	}

	public void signUp(String userName, String password) {
		// TODO Auto-generated method stub
		 getSignUserNameTF().sendKeys(userName);
		 getSignPasswordTF().sendKeys(password);
		 getSignUpBtn().click();
		
	}

}
