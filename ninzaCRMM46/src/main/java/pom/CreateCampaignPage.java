package pom;

import javax.xml.xpath.XPath;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateCampaignPage {

	public CreateCampaignPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement getCampaignname() {
		return campaignname;
	}

	public WebElement getStatus() {
		return status;
	}

	public WebElement getTargetsize() {
		return targetsize;
	}

	public WebElement getexpectedcloseDate() {
		return expectedclosedate;
	}

	public WebElement getDescription() {
		return description;
	}

	public WebElement getSubmit() {
		return submit;
	}

	@FindBy(name="campaignName")
	private WebElement campaignname;
	
	@FindBy(name="campaignStatus")
	private WebElement status;
	
	@FindBy(name="targetSize")
	private WebElement targetsize;
	
	@FindBy(xpath = "//input[@name='expectedCloseDate']")
	private WebElement expectedclosedate;
	
	@FindBy(xpath = "//textarea[@name='description']")
	private WebElement description;
	
	@FindBy (xpath = "//button[text()='Create Campaign']")
	private WebElement submit;
}
