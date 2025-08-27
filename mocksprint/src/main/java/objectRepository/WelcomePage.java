package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class WelcomePage {
	
	public WebDriver driver;
	
	public WelcomePage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(id = "signin2") 
	private WebElement signupLink;
	

	@FindBy(xpath = "//li[@class='nav-item active']//a[@class='nav-link']")
	private WebElement homeLink;
	
	@FindBy(xpath = "//a[normalize-space()='Contact']")
	private WebElement contactLink;
	
	@FindBy(xpath = "//a[normalize-space()='About us']")
	private WebElement aboutUs;
	
	@FindBy(xpath = "//a[@id='cartur']")
	private WebElement cartLink;
	
	@FindBy(id = "login2")
	private WebElement loginLink;

	public WebElement getSignupLink() {
		return signupLink;
	}
	

	public WebElement getHomeLink() {
		return homeLink;
	}

	public WebElement getContactLink() {
		return contactLink;
	}

	public WebElement getAboutUs() {
		return aboutUs;
	}

	public WebElement getCartLink() {
		return cartLink;
	}

	public WebElement getLoginLink() {
		return loginLink;
	}

}
