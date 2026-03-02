package implementation;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import java.util.Random;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import genericUtility.ExcelUtility;
import genericUtility.JavaUtility;
import genericUtility.PropertyUtility;
import genericUtility.SeleniumUtility;
import pom.CreateCampaignPage;
import pom.HomePage;
import pom.LoginPage;

public class CreateCampaignWithExpectedDate {

	public static void main(String[] args) throws IOException {
		PropertyUtility plib=new PropertyUtility();
		ExcelUtility elib=new ExcelUtility();
		JavaUtility jlib=new JavaUtility();
		SeleniumUtility slib=new SeleniumUtility();
		
		String BROWSER = plib.toReadDataFromPropertyFile("browser");
		String URL = plib.toReadDataFromPropertyFile("url");
		String USERNAME = plib.toReadDataFromPropertyFile("username");
		String PASSWORD= plib.toReadDataFromPropertyFile("password");		
		
		String CAMPAIGNNAME=elib.toReadDataFromExcelFile("Sheet2", 1, 0);
		String TARGETSIZE=elib.toReadDataFromExcelFile("Sheet2", 1, 1);
		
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
		//LOGINPAGE
		LoginPage lp=new LoginPage(driver);
		lp.getUn().sendKeys(USERNAME);
		lp.getPwd().sendKeys(PASSWORD);
		lp.getLoginbutton().click();
		
		//Homepage
		HomePage hp=new HomePage(driver);
		hp.getCreatecampaign().click();
		
		//CreateCampaignPage
		CreateCampaignPage ccp=new CreateCampaignPage(driver);
		ccp.getCampaignname().sendKeys(CAMPAIGNNAME+jlib.randomAlphabet());
		WebElement targetSize= ccp.getTargetsize();
		targetSize.clear();
		targetSize.sendKeys(TARGETSIZE);
		ccp.getexpectedcloseDate().sendKeys(jlib.expectedDate());
		ccp.getSubmit().click();
		
		WebElement toastMsg=hp.getToastmsg();
		slib.expliciteWait(driver, toastMsg);
		
		String msg= toastMsg.getText();
		if (msg.contains(CAMPAIGNNAME)) {
			System.out.println("Campaign Is Created");
		}
		else {
			System.out.println("Campaign Is Not Created");
		}
		WebElement profile=hp.getUsericon();
		slib.clickOnElement(driver, profile);
		hp.getLogout().click();
		driver.quit();
	}
}