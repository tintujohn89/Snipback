package testPage.MavenPageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import TestData.ForgotPassword_TestData;
import objectRepository.ForgotPassword_Obj;
import objectRepository.LoginPage_Obj;
import objectRepository.Registration_Obj;
import utilPack.BasePge;

public class ForgotPassword extends BasePge{

	BasePge base;
	Assert asrt;

	public ForgotPassword(WebDriver driver) {
		super(driver);
		base = new BasePge(driver);
	}

	// <summary>
	// Test Case Title : Ensure that the user is required to enter a valid email address in the "Forgot Password" field
	// Automation ID : FP-2
	// </summary>
	public void FP_2_ForgotPassword() {
		//ForgotPassword_TestData ForgotPasswordTestData=new ForgotPassword_TestData();
		Registration_Obj RegistrationObj=new Registration_Obj();
		LoginPage_Obj LoginPageObj = new LoginPage_Obj();

		//Step 1: Click on Login Button
		//Expected: Signin window should be displayed
		base.buttonClick(LoginPageObj.Btn_Login("Login"));
		Assert.assertTrue(base.isExists(LoginPageObj.Btn_Login("Forgot password?")), "User unable to navigate to login page");

		//Step 2: Click on ForgotPassword text
		//Expected: Redirected to ForgotPassword page
		base.buttonClick(LoginPageObj.Btn_Login("Forgot password?"));
		Assert.assertTrue(base.isExists(LoginPageObj.Edt_LoginEmail("forgot-email")),"User unable to navigate to Forgot Password page");

		//Step 3: Enter invalid email address in the email address field
		//Expected: entered email address visible in text field
		base.setData(LoginPageObj.Edt_LoginEmail("forgot-email"), ForgotPassword_TestData.FP_2_ForgotPasswordInvalidEmail);

		//Step 4: Click submit button
		//Expected: Error message should be visible(Please enter the valid email, the invalid characters are &/\#,+()$~%.^':*?<>{}")
		base.buttonClick(LoginPageObj.Btn_SingnIn("forgot-submit"));
		Assert.assertTrue(base.isExists(RegistrationObj.Edt_SignUpMinConfPassword("commonValidateErr active")),"User is able to enter invalid emailaddress");
	}

	// <summary>
	// Test Case Title : "Verify that entering a valid registered email sends a password reset link.
	// Automation ID : FP-3
	// </summary>
	public void FP_3_ForgotPassword() {
		//ForgotPassword_TestData ForgotPasswordTestData=new ForgotPassword_TestData();
		Registration_Obj RegistrationObj=new Registration_Obj();
		LoginPage_Obj LoginPageObj = new LoginPage_Obj();

		//Step 1: Click on Login Button
		//Expected: Signin window should be displayed
		base.buttonClick(LoginPageObj.Btn_Login("Login"));
		Assert.assertTrue(base.isExists(LoginPageObj.Btn_Login("Forgot password?")), "User unable to navigate to login page");

		//Step 2: Click on ForgotPassword text
		//Expected: Redirected to ForgotPassword page
		base.buttonClick(LoginPageObj.Btn_Login("Forgot password?"));
		Assert.assertTrue(base.isExists(LoginPageObj.Edt_LoginEmail("forgot-email")),"User unable to navigate to Forgot Password page");

		//Step 3: Enter valid email address in the email address field
		//Expected: entered email address visible in text field
		base.setData(LoginPageObj.Edt_LoginEmail("forgot-email"), ForgotPassword_TestData.FP_3_ForgotPasswordValidEmail);

		//Step 4: Click submit button
		//Expected: One-time passcode page should be visible with the text "A one-time passcode has been sent to your registered email address. Please check your inbox."
		base.buttonClick(LoginPageObj.Btn_SingnIn("forgot-submit"));
		Assert.assertTrue(base.isExists(RegistrationObj.Edt_SignUpPopupPassword("otp-result")),"User is not sent a One-time passcode to reset password");
	}

	// <summary>
	// Test Case Title : "Verify that the user can navigate to the "Forgot Password" icon from the login page.
	// Automation ID : FP-1
	// </summary>
	public void FP_1_ForgotPassword() throws InterruptedException {

		//ForgotPassword_TestData ForgotPasswordTestData=new ForgotPassword_TestData();
		LoginPage_Obj LoginPageObj = new LoginPage_Obj();

		//Step 1:"Navigate to the Homepage
		//Expected:The Home Page should be displayed
		base.buttonClick(LoginPageObj.Btn_Login("Login"));
		Assert.assertTrue(base.isExists(LoginPageObj.Btn_SingnIn("login_submit")));

		//Step 2: Click on Forgot Password Link
		//Expected: Redirected to Forgot Password Page
		base.buttonClick(LoginPageObj.Btn_Login("Forgot password?"));
		Thread.sleep(2000);
		String CurrentURL=driver.getCurrentUrl();
		Assert.assertEquals(ForgotPassword_TestData.FP_1_ForgotPasswordURL, CurrentURL,"User unable to navigate to the Forgot Password page");	
	}	


	///<summary>
	///Test Case Title : Ensure that the one time password is valid.  
	///Automation ID : ForgotPassword_ValidEmail
	///</summary>


	public void ForgotPassword_ValidEmail() throws InterruptedException 
	{
		LoginPage_Obj LoginPageObj=new LoginPage_Obj();
		Registration_Obj RegistrationObj= new Registration_Obj();
		ForgotPassword_Obj ForgotPasswordObj = new ForgotPassword_Obj();	       

		//Step 1: Navigate to the Homepage 
		//Expected: User should be navigated to Homepage  		      					
		base.buttonClick(LoginPageObj.Btn_Login("Login"));
		Assert.assertTrue(base.isExists(LoginPageObj.Btn_Login("Forgot password?")),"User cannot naviagate to the login page");

		//Step 2: Click on Forgot Password link
		//Expected:User should be navigated to Reset Password page
		base.buttonClick(LoginPageObj.Btn_Login("Forgot password?"));
		Assert.assertTrue(base.isExists(LoginPageObj.Edt_LoginEmail("forgot-email")),"Reset Password page is not displayed");

		//Step 3: Enter Email address in field 
		//Expected: User should be able to enter the email address
		String MailOtpName = ForgotPassword_TestData.FP_3_ForgotPasswordValidEmail1;
		base.setData(LoginPageObj.Edt_LoginEmail("forgot-email"), MailOtpName+ForgotPassword_TestData.FP_3_ForgotPasswordValidEmail);
		base.GetValue(LoginPageObj.Edt_LoginEmail("forgot-email"));

		//Step 4:Click on Submit button
		//Expected: User should be able to view a message that Reset password link successfully sent to your Email
		base.buttonClick(LoginPageObj.Btn_SingnIn("forgot-submit"));
		Assert.assertTrue(base.isExists(RegistrationObj.Edt_SignUpPopupPassword("forgot-result-success")),
				"Unable to view the message Reset password link sucessfully sent to your Email");
		Thread.sleep(10000); // Wait for OTP to arrive

		//Step 5 : Check whether the OTP is received
		//User must have recieved a OTP in the given mailId

		//Open a new tab and go to maildrop.cc
		((JavascriptExecutor) driver).executeScript("window.open()");
		Thread.sleep(2000);

		// Switch to new tab
		String originalHandle = driver.getWindowHandle();
		for (String handle : driver.getWindowHandles()) {
			if (!handle.equals(originalHandle)) {
				driver.switchTo().window(handle);
				break;
			}
		}

		driver.get("https://maildrop.cc/");
		Thread.sleep(10000); // Wait for the inbox to load

		//Enter the user mailId
		base.setData(RegistrationObj.Edt_Name("view-this-mailbox"), MailOtpName);
		base.buttonClick(RegistrationObj.Btn_ViewMailbox());
		Thread.sleep(4000);

		base.GetValue(RegistrationObj.Edt_Name("view-this-mailbox"));
		Thread.sleep(3000);
		base.setZoom(driver, 80);
		driver.switchTo().frame(0);

		// Switch to the email iframe
		// Locate and click Reset Password button using JavaScript (more reliable)
		By resetBtnLocator = LoginPageObj.Btn_Login("Reset Password");
		WebDriverWait wait = new WebDriverWait(driver, 20);
		WebElement resetBtn = wait.until(ExpectedConditions.elementToBeClickable(resetBtnLocator));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", resetBtn);

		// Switch back to default content before switching tabs
		driver.switchTo().defaultContent();

		// Switch to newly opened tab (Reset Password page)
		base.switchToWindowByIndex(driver, 2);// Adjust if necessary (0=original, 1=maildrop, 2=reset pwd)
		
		Thread.sleep(3000);

		//Enter and Confirm the new Password
		String newPassword = ForgotPassword_TestData.FP_3_NewPassword+BasePge.CreateRandomNumber(2); //New Password
		base.setData(LoginPageObj.Edt_LoginEmail("new_password"), newPassword);

		base.setData(LoginPageObj.Edt_LoginEmail("confirm_password"), newPassword);

		base.buttonClick(LoginPageObj.Btn_SingnIn("reset-submit-password"));
		Thread.sleep(5000);
		Assert.assertTrue(base.isExists(ForgotPasswordObj.Ele_FilmPage()), "User was not naviagted to his Snipback Account!!!");

		
	}


	///<summary>
	///Test Case Title : Verify that entering an unregistered email displays an appropriate error message.
	///Automation ID : ForgotPassword_WrongEmail
	///</summary>


	public void ForgotPassword_WrongEmail()

	{
		LoginPage_Obj LoginPageObj = new LoginPage_Obj();
		Registration_Obj RegistrationObj=new Registration_Obj();
		//ForgotPassword_TestData ForgotPasswordTestData=new ForgotPassword_TestData();

		//Step 1: Click on Login Button
		//Expected: Signin window should be displayed
		base.buttonClick(LoginPageObj.Btn_Login("Login"));
		Assert.assertTrue(base.isExists(LoginPageObj.Btn_Login("Forgot password?")), "User unable to navigate to login page");

		//Step 2: Click on ForgotPassword text
		//Expected: Redirected to ForgotPassword page
		base.buttonClick(LoginPageObj.Btn_Login("Forgot password?"));
		Assert.assertTrue(base.isExists(LoginPageObj.Edt_LoginEmail("forgot-email")),"User unable to navigate to Forgot Password page");

		//Step 3: Enter email address which is not signedup in the email address field
		//Expected: entered email address visible in text field
		base.setData(LoginPageObj.Edt_LoginEmail("forgot-email"), ForgotPassword_TestData.FP_4_ForgotPasswordUnregistereddEmail);
		String Email= base.GetValue(LoginPageObj.Edt_LoginEmail("forgot-email"));
		Assert.assertEquals(Email, ForgotPassword_TestData.FP_4_ForgotPasswordUnregistereddEmail,"Entered email address is not visible in text field");

		//Step 4: Click submit button
		//Expected: One-time passcode page should be visible with the text "User not found."
		base.buttonClick(LoginPageObj.Btn_SingnIn("forgot-submit"));
		Assert.assertTrue(base.isExists(RegistrationObj.Edt_SignUpPopupPassword("forgot-result")),
				"One-time passcode pagein not visible with the text (User not found)");
		
	}


}
