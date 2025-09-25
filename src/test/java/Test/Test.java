package Test;

import org.testng.Assert;

import Base.Base;
import Page.Login;
import Page.Register;

public class Test extends Base {

	@org.testng.annotations.Test(priority = 0)
	public void reg() {
	
	test=extent.createTest("Registration Page");
	Register r= new Register(driver);
	r.enterfirstname("Balu");
	r.enterlastname("Jay");
	r.entermail("kaido369@gmail.com");
	r.enterphonenumber("7489380923");
	r.enterpassword("baalu369");
	r.enterconfpass("baalu369");
	r.clicksubscribe();
	r.clickagree();
	
	r.clickcontinue();
	Boolean d= r.logovisible();
	Assert.assertTrue(true);
	driver.navigate().to("https://ecommerce-playground.lambdatest.io/index.php?route=account/login");
}
	@org.testng.annotations.Test(priority=1)
	public void log() {
		test=extent.createTest("Loginpage");
		Login l= new Login(driver);
		
	   String t	=l.heading();
	    Assert.assertTrue(t.contains("Returning Customer"));
		l.entergmail("kaido369@gmail.com");
		l.enterpassword("baalu369");
	
		l.clicklogin();
	}
}