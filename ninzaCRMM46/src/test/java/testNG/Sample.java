package testNG;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Sample {

	@Test
	public void zepto() {
		Reporter.log("order from zepto",true);
	}
	@Test
	public void flipkartMinutes() {
		Reporter.log("order from flipkar", true);
	}
	@Test
	public void blinkit() {
		Reporter.log("order from blinkit", true);
	}
	
	@Test
	public void amazon() {
		Reporter.log("order from amazon", true);
	}
	@Test
	public void instamart() {
		Reporter.log("order from instamart", true);
	}
	
}
