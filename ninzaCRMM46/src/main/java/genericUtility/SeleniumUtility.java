
package genericUtility;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SeleniumUtility {
	public void toMaximize (WebDriver driver) {
		driver.manage().window().maximize();
	}
	public void implecitWait(WebDriver driver) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	public void expliciteWait(WebDriver driver, WebElement ele) {
		WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(ele));
	}
	public void selectByIndex(WebElement ele, int index) {
		Select sel = new Select(ele);
		sel.selectByIndex(index);
	}
	public void selectedByValue(WebElement ele, String value) {
		Select sel= new Select(ele);
		sel.selectByValue(value);
	}
	public void selectByVisibleText(WebElement ele, String text) {
		Select sel= new Select(ele);
		sel.selectByVisibleText(text);
	}
	public void mousehover(WebDriver driver, WebElement ele) {
		Actions act= new Actions(driver);
		act.moveToElement(ele).perform();
	}
	public void clickOnElement(WebDriver driver,WebElement ele) {
		Actions act= new Actions(driver);
		act.moveToElement(ele).click().perform();
	}
	public void doubleClick(WebDriver driver, WebElement ele) {
		Actions act= new Actions(driver);
		act.doubleClick(ele).perform();
	}
	public void rightClick(WebDriver driver, WebElement ele) {
		Actions act= new Actions(driver);
		act.contextClick(ele).perform();
	}
	
	public void clearText(WebElement element, WebDriver driver)
	{
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(30));
		wait.until(ExpectedConditions.visibilityOf(element));
	}
	public void moveToElement(WebDriver driver, WebElement element)
	{
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(30));
		wait.until(ExpectedConditions.visibilityOf(element));
		Actions actions=new Actions(driver);
		actions.moveToElement(element).perform();
	}
	public void scrollToElement(WebDriver driver, WebElement element)
	{
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(30));
		wait.until(ExpectedConditions.visibilityOf(element));
		Actions actions=new Actions(driver);
		actions.scrollToElement(element).perform();
	}

	public void clickHoldElement(WebDriver driver, WebElement element)
	{
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(30));
		wait.until(ExpectedConditions.visibilityOf(element));
		Actions actions=new Actions(driver);
		actions.clickAndHold(element).perform();
	}

	public void releaseElement(WebDriver driver, WebElement element)
	{
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(30));
		wait.until(ExpectedConditions.visibilityOf(element));
		Actions actions=new Actions(driver);
		actions.release(element).perform();
	}

	public void enterDataElement(WebDriver driver, WebElement element, String value)
	{
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(30));
		wait.until(ExpectedConditions.visibilityOf(element));
		Actions actions=new Actions(driver);
		actions.sendKeys(value).pause(Duration.ofSeconds(2)).perform();;
	}

	public void dragDropElement(WebDriver driver, WebElement sourceElement, WebElement targetElement)
	{
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(30));
		wait.until(ExpectedConditions.visibilityOf(sourceElement));
		wait.until(ExpectedConditions.visibilityOf(targetElement));
		Actions actions=new Actions(driver);
		actions.dragAndDrop(sourceElement, targetElement).perform();
	}

	public void dragDropSlider(WebDriver driver, WebElement element, int x, int y)
	{
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(30));
		wait.until(ExpectedConditions.visibilityOf(element));
		Actions actions=new Actions(driver);
		actions.dragAndDropBy(element, x, y).perform();;
	}
	public void javascriptClick(WebDriver driver, WebElement element)
	{
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(30));
		wait.until(ExpectedConditions.visibilityOf(element));
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].click()", element);
	}
}