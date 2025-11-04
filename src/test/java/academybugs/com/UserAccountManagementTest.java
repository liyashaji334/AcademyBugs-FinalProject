package academybugs.com;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;
import Utilitys.ScreenshotUtility;
import Utilitys.WaitUtility;

public class UserAccountManagementTest extends ParentClass {
	
	
	
	@Test(priority=1)
	
	public void validNewUserRegistration()
	{
		WebElement product1=driver.findElement(By.xpath("//a[@class='ec_image_link_cover']"));
		product1.click();
		WebElement signUp = WaitUtility.waitForVisible(driver,By.xpath("//a[@class='ec-signup-link signup-link-widget']"));
		signUp.click();
		WebElement firstName=WaitUtility.waitForVisible(driver,By.xpath("//input[@id='ec_account_register_first_name']"));
		firstName.sendKeys("maya");
		WebElement lastName=driver.findElement(By.xpath("//input[@id='ec_account_register_last_name']"));
		lastName.sendKeys("vinod");
		String firstNameValue = firstName.getAttribute("value");
		String validEmail = firstNameValue + System.currentTimeMillis() + "@gmail.com";
		WebElement emailId=driver.findElement(By.xpath("//input[@id='ec_account_register_email']"));
		emailId.sendKeys(validEmail);
		WebElement retypeEmail=driver.findElement(By.xpath("//input[@id='ec_account_register_retype_email']"));
		retypeEmail.sendKeys(validEmail);
		WebElement password=driver.findElement(By.xpath("//input[@id='ec_account_register_password']"));
		password.sendKeys("maya@1234");
		WebElement retypePassword=driver.findElement(By.xpath("//input[@id='ec_account_register_password_retype']"));
		retypePassword.sendKeys("maya@1234");
		WebElement subscription=WaitUtility.waitForVisible(driver,By.xpath("//input[@id='ec_account_register_is_subscriber']"));
		subscription.click();
		WebElement register=driver.findElement(By.xpath("//input[@class='ec_account_button']"));
		register.click();
		Assert.assertTrue(driver.getCurrentUrl().contains("account"));
		System.out.println("User Registration completed Successfully")	;
		
	}
	@Test(priority=2)
	public void registeredUserChangePasswordAndEditEmail()
	{
		//change Password
		WebElement changePassword=WaitUtility.waitForVisible(driver,By.linkText("change password"));
		changePassword.click();
		WebElement currentPassword=driver.findElement(By.id("ec_account_password_current_password"));
		currentPassword.sendKeys("maya@1234");
		WebElement newPassword=driver.findElement(By.id("ec_account_password_new_password"));
		newPassword.sendKeys("mayavi@12");
		WebElement retypePassword=driver.findElement(By.id("ec_account_password_retype_new_password"));
		retypePassword.sendKeys("mayavi@12");
		WebElement update=driver.findElement(By.cssSelector("input[type='submit'][value='UPDATE']"));
		update.click();
		WebElement msg=WaitUtility.waitForVisible(driver, By.xpath("//div[@class='ec_account_success']"));
		String passwordSuccessMsg=msg.getText();
		Assert.assertEquals(passwordSuccessMsg, "Your password was updated successfully.","Password update message not matched!");
		System.out.println(passwordSuccessMsg);
		
		//Edit Primary Email address
		WebElement basicInfo=WaitUtility.waitForVisible(driver,By.linkText("basic information"));
		basicInfo.click();
		String name="mayavinod";
		String validEmail = name + System.currentTimeMillis() + "@gmail.com";
		WebElement newEmail=driver.findElement(By.id("ec_account_personal_information_email"));
		newEmail.clear();
		newEmail.sendKeys(validEmail);
		WebElement updateEmail=driver.findElement(By.cssSelector("input[type='submit'][value='UPDATE']"));
		updateEmail.click();
		WebElement emailEditMsg=WaitUtility.waitForVisible(driver, By.xpath("//div[@class='ec_account_success']"));
		String personalInfoSuccess=emailEditMsg.getText();
		String expectedMsg="Your personal information was updated successfully.";
		Assert.assertEquals(personalInfoSuccess, expectedMsg);
		System.out.println(personalInfoSuccess);
		
		
	}
	@Test(priority=3)
	public void userLogout()
	{
		WebElement logout=WaitUtility.waitForVisible(driver, By.linkText("sign out"));
		logout.click();
		Assert.assertTrue(driver.getCurrentUrl().contains("ec_page=login"),"User not redirected to login page after password change or signout");
		System.out.println("User logged out successfully.");
	}
	@Test(priority=4)
	public void userLoginWithInvalidCredentials()
	{
		WebElement emailId=driver.findElement(By.xpath("//input[@id='ec_account_login_email']"));
		emailId.sendKeys("meeraqwerty@gmail.com");
		WebElement password=driver.findElement(By.xpath("//input[@id='ec_account_login_password']"));
		password.sendKeys("123456567");
		driver.findElement(By.xpath("//button[@class='ec_account_button signin-gui-bug']")).click();
		
		WaitUtility.waitForVisible(driver,By.xpath("//div[@id='bug-popup']"));
		WebElement issues = driver.findElement(By.cssSelector("input[type='radio'][value='Visual']"));
		issues.click();
		WebElement result = WaitUtility.waitForVisible(driver,By.cssSelector("input[type='radio'][value='The text of the Sign In button is centered vertically']"));
		result.click();
		ScreenshotUtility.takeScreenshot(driver, "D:\\MainProject\\src\\test\\resources\\screenshots\\signinbug.png");
		WebElement submit = driver.findElement(By.xpath("//button[@id='submit-popup']"));
		submit.click();
		
		WaitUtility.waitForVisible(driver,By.xpath("//div[@id='bug-popup']"));
		WebElement viewIssue = driver.findElement(By.xpath("//button[@id='view-report']"));
		viewIssue.click();
		WebElement signIn=WaitUtility.waitForClickable(driver,By.xpath("//button[@class='ec_account_button signin-gui-bug']"));
		signIn.click();
		WebElement invalidError=WaitUtility.waitForVisible(driver, By.xpath("//div[@class='ec_account_error']"));
		String emailPasswordError=invalidError.getText();
		String expectedMsg="The username or password you entered is incorrect. Forgot Your Password?";
		Assert.assertEquals(emailPasswordError, expectedMsg);
		System.out.println(emailPasswordError);  
	}
	@Test(priority=5)
	public void forgotPassword()
	{
		WebElement forgotPassword=driver.findElement(By.linkText("Forgot Your Password?"));
		forgotPassword.click();
		WebElement emailId=WaitUtility.waitForVisible(driver, By.id("ec_account_forgot_password_email"));
		emailId.sendKeys("liyashaji@gmail.com");
		WebElement retrievePassword=driver.findElement(By.cssSelector("input[type='button'][value='RETRIEVE PASSWORD']"));
		retrievePassword.click();
		ScreenshotUtility.takeScreenshot(driver, "D:\\MainProject\\src\\test\\resources\\screenshots\\retrievepassword.png");
	}
}
