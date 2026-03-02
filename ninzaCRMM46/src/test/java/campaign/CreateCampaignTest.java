package campaign;

import java.io.IOException;


import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import config.BaseClass;

import pom.CreateCampaignPage;
import pom.HomePage;
@Listeners(listener.ListenerImplimentation.class)
public class CreateCampaignTest extends BaseClass {

	@Test(groups = "smoke")
	public void CreateCampaignWithMandatoryFieldTest() throws EncryptedDocumentException, IOException {
		
		
		String CAMPAIGNNAME = elib.toReadDataFromExcelFile("Sheet2", 1, 0);
		String TARGETSIZE = elib.toReadDataFromExcelFile("Sheet2", 1, 1);
		
		//Homepage
		HomePage hp=new HomePage(driver);
		hp.getCreatecampaign().click();
		
		//CreateCampaignPage
		CreateCampaignPage ccp=new CreateCampaignPage(driver);
		String cn=CAMPAIGNNAME+jlib.randomAlphabet();
	    ccp.getCampaignname().sendKeys(cn);
		WebElement targetSize= ccp.getTargetsize();
		targetSize.clear();
		targetSize.sendKeys(TARGETSIZE);
		ccp.getSubmit().click();
		
		WebElement toastMsg=hp.getToastmsg();
		slib.expliciteWait(driver, toastMsg);
		
		String msg= toastMsg.getText();
		System.out.println(msg);
		Assert.assertEquals("Campaign "+cn+" Successfully Added", msg);
		
	}
	
	@Test(groups = "smoke")
	public void CreateCampaignWithExpectedDateTest() throws EncryptedDocumentException, IOException {
		String CAMPAIGNNAME=elib.toReadDataFromExcelFile("Sheet2", 1, 0);
		String TARGETSIZE=elib.toReadDataFromExcelFile("Sheet2", 1, 1);
		
		//Homepage
		HomePage hp=new HomePage(driver);
		hp.getCreatecampaign().click();
		
		//CreateCampaignPage
		CreateCampaignPage ccp=new CreateCampaignPage(driver);
		String cn=CAMPAIGNNAME+jlib.randomAlphabet();
		ccp.getCampaignname().sendKeys(cn);
		WebElement targetSize= ccp.getTargetsize();
		targetSize.clear();
		targetSize.sendKeys(TARGETSIZE);
		ccp.getexpectedcloseDate().sendKeys(jlib.expectedDate());
		ccp.getSubmit().click();
		
		WebElement toastMsg=hp.getToastmsg();
		slib.expliciteWait(driver, toastMsg);
		
		String msg= toastMsg.getText();
		System.out.println(msg);
		Assert.assertEquals("Campaign "+cn+" Successfully Added", msg);
		
	}
	
	@Test
	public void CreateCampaignWithStatusAndDesctest() throws EncryptedDocumentException, IOException {
			String CAMPAIGNNAME = elib.toReadDataFromExcelFile("Sheet2", 1, 0);
			String STATUS = elib.toReadDataFromExcelFile("Sheet2", 1, 2);
			String DESCRIPTION = elib.toReadDataFromExcelFile("Sheet2", 1, 3);
							
			//Homepage
			HomePage hp=new HomePage(driver);
			hp.getCreatecampaign().click();
			
			//CreateCampaignPage
			CreateCampaignPage ccp=new CreateCampaignPage(driver);
			String cn=CAMPAIGNNAME+jlib.randomAlphabet();
			ccp.getCampaignname().sendKeys(cn);
			ccp.getStatus().sendKeys(STATUS);
			ccp.getDescription().sendKeys(DESCRIPTION);
			ccp.getSubmit().click();
			
			WebElement toastMsg=hp.getToastmsg();
			slib.expliciteWait(driver, toastMsg);
			
			String msg= toastMsg.getText();
			System.out.println(msg);
			Assert.assertEquals("Campaign "+cn+" Successfully Added", msg);
			
	}
}
