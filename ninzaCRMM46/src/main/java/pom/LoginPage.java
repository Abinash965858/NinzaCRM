package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

	public LoginPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id="username")
	private WebElement un;
	
	@FindBy(id="inputPassword")
	private WebElement pwd;
	
	@FindBy(xpath = "//button[text()='Sign In']")
	private WebElement loginbutton;
	
	public WebElement getUn() {
		return un;
	}

	public WebElement getPwd() {
		return pwd;
	}

	public WebElement getLoginbutton() {
		return loginbutton;
	}
}
