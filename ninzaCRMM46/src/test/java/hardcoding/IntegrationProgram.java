package hardcoding;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class IntegrationProgram {

	public static void main(String[] args) throws InterruptedException {
		ChromeOptions setting=new ChromeOptions();
		Map<String, Object> prefs= new HashMap<>();
		prefs.put("profile.password_manager_leak_detection", false);
		setting.setExperimentalOption("prefs", prefs);
		WebDriver driver = new ChromeDriver(setting);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("http://49.249.28.218:8098/");
		driver.findElement(By.id("username")).sendKeys("rmgyantra");
		driver.findElement(By.id("inputPassword")).sendKeys("rmgy@9999");
		driver.findElement(By.xpath("//button[text()='Sign In']")).click();
		driver.findElement(By.xpath("//a[normalize-space()='Contacts']")).click();
		driver.findElement(By.xpath("//span[normalize-space()='Create Contact']")).click();
		driver.findElement(By.name("organizationName")).sendKeys("abcdefg");
		driver.findElement(By.name("contactName")).sendKeys("abhi");
		driver.findElement(By.name("title")).sendKeys("Ninza");
		driver.findElement(By.name("mobile")).sendKeys("8144522152");
		driver.findElement(By.name("email")).sendKeys("abinash@gmail.com");
		driver.findElement(By.xpath("//div[@class='form-group']//div//button[@type='button']//*[name()='svg']")).click();
		
		Set<String> allWindowHandle=driver.getWindowHandles();
		for(String s:allWindowHandle)
		{
			driver.switchTo().window(s);
			if(driver.getTitle().contains(s))
			{
				Select select= new Select(driver.findElement(By.xpath("//div[@class=\"search-container\"]//select")));
				select.selectByContainsVisibleText("Campaign Name");
			}
		}
		driver.findElement(By.xpath("//option[text()='Campaign Name']")).click();
		driver.findElement(By.xpath("//input[@placeholder='Search']")).sendKeys("ninzaspider");
		driver.findElement(By.xpath("//button[text()='Select']")).click();
		allWindowHandle=driver.getWindowHandles();
		for(String s:allWindowHandle)
		{
			driver.switchTo().window(s);
			if(driver.getTitle().contains("Ninza"))
			driver.findElement(By.xpath("//button[text()='Create Contact']")).click();
		}
		WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement toastMsg=driver.findElement(By.xpath("//div[@role='alert']"));
		wait.until(ExpectedConditions.visibilityOf(toastMsg));
		String msg= toastMsg.getText();
		if (msg.contains("abhi")) {
			System.out.println("Contact Is Created");
		}
		else {
			System.out.println("Contact Is Not Created");
		}
		WebElement profile=driver.findElement(By.xpath("//div[@class='user-icon']"));
		Actions act= new Actions(driver);
		act.moveToElement(profile).click().build().perform();
		driver.findElement(By.xpath("//div[text()='Logout ']")).click();
		driver.quit();
	}

	}

