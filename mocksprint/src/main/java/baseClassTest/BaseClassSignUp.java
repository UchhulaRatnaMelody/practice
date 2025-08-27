package baseClassTest;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeTest;

import com.graphbuilder.math.func.FactFunction;

import genericFileUtility.PropertyFileUtlity;
import genericFileUtility.WebDriverUtlity;
import objectRepository.WelcomePage;
import objectRepository.signUpPage;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.AfterSuite;

public class BaseClassSignUp {
	public WebDriver driver;
	//object creating
	 PropertyFileUtlity pf = new PropertyFileUtlity();
	 
	 WebDriverUtlity wb = new WebDriverUtlity();
 
  @BeforeMethod
  public void beforeMethod() throws IOException {
	  
	  //clicking on signup link
	  WelcomePage wp = new WelcomePage(driver);
	  wp.getSignupLink().click();
	  
	  //reading un and pwd from PropertyFileUtility
	  String UserName = pf.readDataFromPropertyFile("UN");
	  String Password = pf.readDataFromPropertyFile("PWD");
	 
	  
	  signUpPage sp = new signUpPage(driver);
	  sp.signUp(UserName,Password);
	  
	  
	  
  }

  @AfterMethod
  public void afterMethod() {
  }

  @BeforeClass
  public void beforeClass() throws IOException {
	  
	  // creating object for propertyFileUtility class and reading browser data
	 
	  String Broswer = pf.readDataFromPropertyFile("browser");
	  String url = pf.readDataFromPropertyFile("url");
	  
	  //cross-browser testing
	  if(Broswer.equalsIgnoreCase("edge")) {
		driver = new EdgeDriver();  
	  }
	  else if (Broswer.equalsIgnoreCase("fire fox")) {
		  driver = new FirefoxDriver();	
	}
	  else {
		  driver = new ChromeDriver();
	  }
	  
	  driver.get(url);
	  wb.waitForPageToLoad(driver);
  }

  @AfterClass
  public void afterClass() {
	  
	  //closing the application
	  driver.quit();
  }

  @BeforeTest
  public void beforeTest() {
	  System.out.println("Pre condition----------");
  }

  @AfterTest
  public void afterTest() {
	  System.out.println("Post condition-----------");
  }

  @BeforeSuite
  public void beforeSuite() {
	  System.out.println("DataBase Connectivity---------");
  }

  @AfterSuite
  public void afterSuite() {
	  System.out.println("DataBase Disconnected---------");
  }

}
