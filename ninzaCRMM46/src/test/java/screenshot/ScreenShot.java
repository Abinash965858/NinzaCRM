package screenshot;

import java.util.Date;
import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
public class ScreenShot {

	public static void main(String[] args) throws IOException {
		Date d=new Date();
		String newdate=d.toString().replace(" ", " ").replace(":", "_");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://49.249.28.218:8098/");
		TakesScreenshot ts=(TakesScreenshot)driver;
		File temp = ts.getScreenshotAs(OutputType.FILE);
		File perm=new File("./screenshot/ninza_"+newdate+".png");
		FileHandler.copy(temp, perm);
	}
}
