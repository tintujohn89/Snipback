package testScenario.ForgotPassword;

import org.testng.annotations.Test;

import testPage.MavenPageObject.ForgotPassword;
import utilPack.BaseTest;

public class ForgotPassword_Test extends BaseTest 
{		

	@Test()
	public void FP_1_ForgotPasswordTest() throws Exception 
	{	
		ForgotPassword forgotPassword = new ForgotPassword(getDriver());	
		forgotPassword.FP_1_ForgotPassword();
	}

	@Test()
	public void FP_2_ForgotPasswordTest() throws Exception 
	{	
		ForgotPassword forgotPassword = new ForgotPassword(getDriver());	
		forgotPassword.FP_2_ForgotPassword();
	}

	@Test()
	public void FP_3_ForgotPasswordTest() throws Exception 
	{	
		ForgotPassword forgotPassword = new ForgotPassword(getDriver());	
		forgotPassword.FP_3_ForgotPassword();
	}

	@Test()
	public void ForgotPassword_ValidEmail() throws Exception 
	{	
		ForgotPassword forgotPassword = new ForgotPassword(getDriver());	
		forgotPassword.ForgotPassword_ValidEmail();			
	}

	@Test()
	public void ForgotPassword_WrongEmail() throws Exception 
	{	
		ForgotPassword forgotPassword = new ForgotPassword(getDriver());	
		forgotPassword.ForgotPassword_WrongEmail();
	}


}
