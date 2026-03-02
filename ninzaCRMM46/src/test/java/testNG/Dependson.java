package testNG;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Dependson {

	@Test()
	public void CreateAccount() {
		Reporter.log("account is created" ,true);
	}
	@Test(dependsOnMethods = "CreateAccount")
	public void UpdateAccount() {
		Reporter.log("account is updated" ,true);
	}
	@Test(dependsOnMethods = "UpdateAccount")
	public void DeleteAccount() {
		Reporter.log("account is deleted" ,true);
	}
}
