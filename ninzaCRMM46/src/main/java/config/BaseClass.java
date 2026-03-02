package config;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import org.testng.annotations.BeforeMethod;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;

import genericUtility.ExcelUtility;
import genericUtility.JavaUtility;
import genericUtility.PropertyUtility;
import genericUtility.SeleniumUtility;
import pom.HomePage;
import pom.LoginPage;

public class BaseClass {

	public static WebDriver sdriver=null;
	public PropertyUtility plib=new PropertyUtility();
	public ExcelUtility elib=new ExcelUtility();
	public JavaUtility jlib=new JavaUtility();
	public SeleniumUtility slib=new SeleniumUtility();
	public WebDriver driver=null;
	@BeforeSuite(groups = "smoke")
	public void beforesuite() {
		Reporter.log("establish db connection--beforesuite",true);
	}
	@AfterSuite(groups = "smoke")
	public void aftersuite() {
		Reporter.log("closing db connection--aftersuite",true);
	}
	@BeforeTest(groups = "smoke")
	public void beforetest() {
		Reporter.log("used for parallel testing--beforetest",true);
	}
	@AfterTest(groups = "smoke")
	public void aftertest() {
		Reporter.log("used for parallel testing--aftertest",true);
	}
	//@Parameters("BROWSER")
	@BeforeClass(groups = "smoke")
	public void beforeclass() throws IOException {
		String BROWSER = System.getProperty("browser");
		//String BROWSER = plib.toReadDataFromPropertyFile("browser");
		//String BROWSER=browser;

		if (BROWSER.equals("chrome")) {
			ChromeOptions setting=new ChromeOptions();
			Map<String, Object> prefs= new HashMap<>();
			prefs.put("profile.password_manager_leak_detection", false);
			setting.setExperimentalOption("prefs", prefs);
			driver=new ChromeDriver(setting);
		}
		else if (BROWSER.equals("edge")) {
			driver= new EdgeDriver();
		}
		else if (BROWSER.equals("firefox")) {
			driver= new FirefoxDriver();
		}
		slib.toMaximize(driver);
		slib.implecitWait(driver);
		sdriver=driver;
	}
	@AfterClass(groups = "smoke")
	public void afterclass() {
		driver.quit();

	}
	@BeforeMethod(groups = "smoke")
	public void beforemethod() throws IOException {
		String URL = plib.toReadDataFromPropertyFile("url");
		String USERNAME = plib.toReadDataFromPropertyFile("username");
		String PASSWORD= plib.toReadDataFromPropertyFile("password");	
		driver.get(URL);
        //login
		LoginPage lp=new LoginPage(driver);
		lp.getUn().sendKeys(USERNAME);
		lp.getPwd().sendKeys(PASSWORD);
		lp.getLoginbutton().click();

	}
	@AfterMethod(groups = "smoke")
	public void aftermethod() {
		HomePage hp=new HomePage(driver);
		WebElement profile=hp.getUsericon();
		slib.clickOnElement(driver, profile);
		hp.getLogout().click();
	}
}
