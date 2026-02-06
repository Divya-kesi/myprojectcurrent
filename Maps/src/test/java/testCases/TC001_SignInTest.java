package testCases;

import org.testng.annotations.Test;

import pageObjects.HomePage;
import testBase.BaseClass;

public class TC001_SignInTest extends BaseClass{
	@Test(groups = {"Sanity", "Master"})
	public void verify_accountSignIn() throws InterruptedException
	{
		logger.info("*** Starting TC001_SignInTest ***");
		
		//HomePage
		HomePage hp = new HomePage(driver);  
		
		//Tap signIn
		hp.signIn();
		Thread.sleep(3000);
		
		//Enter email address
		hp.setEmail(p.getProperty("email"));
		Thread.sleep(3000);
		
		//Enter password
		hp.setPassword(p.getProperty("password"));
		
		
		
				
				
				
				
	}

}
