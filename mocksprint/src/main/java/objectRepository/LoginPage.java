package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	WebDriver driver;
	public LoginPage(WebDriver driver) {
	this.driver =  driver;
	PageFactory.initElements(driver, this);
		
	}
	 
	@FindBy(id = "loginusername")
	private WebElement UserNameTF;
	
	@FindBy(id = "loginpassword")
	private WebElement PasswordTF;
	
	@FindBy(xpath = "//div[@id='logInModal']//button[@type='button'][normalize-space()='Close']")
	private WebElement closeBtn;
	
	@FindBy(xpath = "//button[normalize-space()='Log in']")
	private WebElement LoginBtn;
	
	
	public WebElement getUserNameTF() {
		return UserNameTF;
	}

	public void setUserNameTF(WebElement userNameTF) {
		UserNameTF = userNameTF;
	}

	public WebElement getPasswordTF() {
		return PasswordTF;
	}

	public void setPasswordTF(WebElement passwordTF) {
		PasswordTF = passwordTF;
	}

	public WebElement getCloseBtn() {
		return closeBtn;
	}

	public void setCloseBtn(WebElement closeBtn) {
		this.closeBtn = closeBtn;
	}

	public WebElement getLoginBtn() {
		return LoginBtn;
	}

	public void setLoginBtn(WebElement loginBtn) {
		LoginBtn = loginBtn;
	}

	public void login(String userName, String password) {
		// TODO Auto-generated method stub
		getUserNameTF().sendKeys(userName);
		getPasswordTF().sendKeys(password);
		getLoginBtn().click();
	}
}
