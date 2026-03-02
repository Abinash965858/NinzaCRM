package testNG;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Enable {

	@Test(enabled = false)
	public void bisal(){
		Reporter.log("bisal");
	}
	@Test(enabled = true)
	public void abinash(){
		Reporter.log("abinash");
	}
	@Test(priority = 1)
	public void gopu(){
		Reporter.log("gopu");
	}
	@Test(priority = 2)
	public void subhendu(){
		Reporter.log("subhendu");
	}
}
