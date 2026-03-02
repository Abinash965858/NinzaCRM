package testNG;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Sample12 {

	@Test
	public void Demo() {
	String expectedTitle="Ninza";
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.get("http://49.249.28.218:8098/");
	String actualTitle=driver.getTitle();
	System.out.println(actualTitle);
	if (actualTitle.equals(expectedTitle)) {
		System.out.println("pass");
	}
	else {
		System.out.println("fail");
	}
	
}
}
