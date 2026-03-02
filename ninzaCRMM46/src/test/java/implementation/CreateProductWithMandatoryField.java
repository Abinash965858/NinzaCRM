package implementation;

import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Locale.Category;
import java.util.Map;
import java.util.Random;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import genericUtility.ExcelUtility;
import genericUtility.JavaUtility;
import genericUtility.PropertyUtility;
import genericUtility.SeleniumUtility;
import pom.CreateCampaignPage;
import pom.CreateProductPage;
import pom.HomePage;
import pom.LoginPage;

public class CreateProductWithMandatoryField {

	public static void main(String[] args) throws IOException  {
		PropertyUtility plib=new PropertyUtility();
		ExcelUtility elib=new ExcelUtility();
		JavaUtility jlib=new JavaUtility();
		SeleniumUtility slib=new SeleniumUtility();
		
		String BROWSER = plib.toReadDataFromPropertyFile("browser");
		String URL = plib.toReadDataFromPropertyFile("url");
		String USERNAME = plib.toReadDataFromPropertyFile("username");
		String PASSWORD = plib.toReadDataFromPropertyFile("password");
		
		String PRODUCTNAME = elib.toReadDataFromExcelFile("Sheet3", 1, 0);
		String QUANTITY = elib.toReadDataFromExcelFile("Sheet3", 1, 1);
		String PRICE = elib.toReadDataFromExcelFile("Sheet3", 1, 2);
		String VENDOR=elib.toReadDataFromExcelFile("Sheet3", 1, 3);
		String CATEGORY=elib.toReadDataFromExcelFile("Sheet3", 1, 4);

		
		WebDriver driver = null;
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
		
		driver.get(URL);
		//login
		LoginPage lp=new LoginPage(driver);
		lp.getUn().sendKeys(USERNAME);
		lp.getPwd().sendKeys(PASSWORD);
		lp.getLoginbutton().click();
		
		//Homepage
        HomePage hp=new HomePage(driver);
		hp.getProduct().click();
		
		//createproductpage
		CreateProductPage cp=new CreateProductPage(driver);
		cp.getAddproduct().click();
		cp.getProductname().sendKeys(PRODUCTNAME+jlib.randomNumber());
		
		WebElement quantity=cp.getQuantity();
		quantity.clear();
		quantity.sendKeys(QUANTITY);
		
		WebElement price=cp.getPrice();
		price.clear();
		price.sendKeys(PRICE);
		
		WebElement catagory=cp.getCategory();
		slib.selectByVisibleText(catagory, CATEGORY);
		
		WebElement vendor=cp.getVendor();
		slib.selectByVisibleText(vendor, VENDOR);
		cp.getAdd().click();
		
				
		WebElement toastMsg=hp.getToastmsg();
		slib.expliciteWait(driver, toastMsg);
		
		String msg= toastMsg.getText();
		if (msg.contains(PRODUCTNAME)) {
			System.out.println("Product Is Created");
		}
		else {
			System.out.println("Product Is Not Created");
		}
		WebElement profile=hp.getUsericon();
		slib.clickOnElement(driver, profile);
		hp.getLogout().click();
		driver.quit();
		
	}
}