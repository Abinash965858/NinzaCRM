package product;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import config.BaseClass;

import pom.CreateProductPage;
import pom.HomePage;
@Listeners(listener.ListenerImplimentation.class)

public class CreateProductTest extends BaseClass{

	@Test
	public void CreateProductWithMandatory() throws EncryptedDocumentException, IOException{
		String PRODUCTNAME = elib.toReadDataFromExcelFile("Sheet3", 1, 0);
		String QUANTITY = elib.toReadDataFromExcelFile("Sheet3", 1, 1);
		String PRICE = elib.toReadDataFromExcelFile("Sheet3", 1, 2);
		String VENDOR=elib.toReadDataFromExcelFile("Sheet3", 1, 3);
		String CATEGORY=elib.toReadDataFromExcelFile("Sheet3", 1, 4);

		//Homepage
        HomePage hp=new HomePage(driver);
		hp.getProduct().click();
		
		//createproductpage
		CreateProductPage cp=new CreateProductPage(driver);
		String pn=PRODUCTNAME+jlib.randomNumber();
		cp.getAddproduct().click();
		cp.getProductname().sendKeys(pn);
		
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
		System.out.println(msg);
		
		Assert.assertEquals("Product "+pn+" Successfully Added", msg);
		
	}
	}
	

