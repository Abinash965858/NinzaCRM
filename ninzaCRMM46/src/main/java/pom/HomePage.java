package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	public HomePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath = "//a[text()='Products']")
	private WebElement product;

	@FindBy(xpath = "//span[text()='Create Campaign']")
	private WebElement createcampaign;
	
	@FindBy(xpath = "//div[@class='user-icon']")
	private WebElement usericon;
	
	@FindBy(xpath="//div[text()='Logout ']")
	private WebElement logout;
	
	@FindBy(xpath = "//div[@role='alert']")
	private WebElement toastmsg;

	public WebElement getProduct() {
		return product;
	}

	public WebElement getCreatecampaign() {
		return createcampaign;
	}

	public WebElement getUsericon() {
		return usericon;
	}

	public WebElement getLogout() {
		return logout;
	}

	public WebElement getToastmsg() {
		return toastmsg;
	}
}
