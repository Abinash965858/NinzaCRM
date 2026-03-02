package testNG;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Priority {

	@Test(priority = 0)
	public void CreateAccount() {
		Reporter.log("account is created" ,true);
	}
	@Test(priority = 1)
	public void UpdateAccount() {
		Reporter.log("account is updated" ,true);
	}
	@Test(priority = 1)
	public void DeleteAccount() {
		Reporter.log("account is deleted" ,true);
	}
	@Test(priority = -1)
	public void login() {
		Reporter.log("login the account" ,true);
	}
}
