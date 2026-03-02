package testNG;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class SampleDataProvider {

	@Test(dataProvider = "logindetails")
	public void demo(String UN,String PWD) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("http://49.249.28.218:8098/");
		driver.findElement(By.id("username")).sendKeys(UN);
		driver.findElement(By.id("inputPassword")).sendKeys(PWD);
	}
	@DataProvider
	public Object[][] logindetails(){
		Object[][] objarr=new Object[3][2];
		objarr[0][0]="abinash";
		objarr[0][1]="abi123";
		
		objarr[1][0]="abcd";
		objarr[1][1]="gdi123";
		
		objarr[2][0]="bicky";
		objarr[2][1]="gop123";
		return objarr;
		
	}
}
