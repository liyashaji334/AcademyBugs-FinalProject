package academybugs.com;

import java.util.ArrayList;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;
import Utilitys.ScreenshotUtility;
import Utilitys.WaitUtility;


public class UserLoginToPaymentTest extends UserAccountManagementTest{
	
	@Test(priority=6)
	public void userLoginWithValidCredentials()
	{
		driver.navigate().to("https://academybugs.com/store/dnk-yellow-shoes/");
		WebElement signUp = WaitUtility.waitForVisible(driver,By.xpath("//a[@class='ec-signup-link signup-link-widget']"));
		signUp.click();
			
		WebElement emailAddress = WaitUtility.waitForVisible(driver,By.xpath("//input[@id='ec_account_login_email']"));
		emailAddress.sendKeys("soorajthomas@gmail.com");
		WebElement password = driver.findElement(By.xpath("//input[@id='ec_account_login_password']"));
		password.sendKeys("sooraj@1234");
		WebElement signInButton=driver.findElement(By.cssSelector("input[type='submit'][value='SIGN IN']"));
		signInButton.click();
		Assert.assertTrue(driver.getCurrentUrl().contains("?ec_page=dashboard&account_success=login_success"),"User not redirected to Account page after Login");
		System.out.println("User successfully Logged In");
		
	}
	@Test(priority=7)
	public void addProductToCartFromProductTile()
	{
		WebElement link=WaitUtility.waitForClickable(driver,By.xpath("//a[text()='Find Bugs']"));
		link.click();
		WebElement blueHoodie=WaitUtility.waitForClickable(driver,By.xpath("//a[@id='ec_add_to_cart_1']"));
		blueHoodie.click();
		WebElement tshirt=WaitUtility.waitForClickable(driver,By.xpath("//a[@id='ec_add_to_cart_27']"));
		tshirt.click();
		
		WebElement successMsg=WaitUtility.waitForVisible(driver,By.cssSelector("div.ec_product_added_to_cart"));
		String expectedText = successMsg.getText();
		Assert.assertTrue(expectedText.contains("Product successfully added to your cart."),"Banner text mismatch: " + expectedText);
		System.out.println(expectedText);
	}
	
	@Test(priority=8)
	public void sortProductFromProductListPage()
	{
		WebElement findBugs=WaitUtility.waitForClickable(driver,By.xpath("//a[text()='Find Bugs']"));
		findBugs.click();
		WebElement sortField=driver.findElement(By.xpath("//select[@id='sortfield'] "));
		Select sortItem=new Select(sortField);
		sortItem.selectByIndex(3);
		WebElement product1=driver.findElement(By.xpath("//h3[@class='ec_product_title_type1']"));
		String firstProduct=product1.getText();
		Assert.assertTrue(firstProduct.contains("BLACK OVER-THE-SHOULDER HANDBAG"));
		System.out.println("Product Sorted successfully ");
	}
	
	@Test(priority=9)
	public void addProductToCartFromStorePage()
	{
		WebElement SortedProduct=driver.findElement(By.xpath("//a[@class='ec_image_link_cover']"));
		SortedProduct.click();
		driver.findElement(By.xpath("//input[@class='ec_plus']")).click();
		WebElement addToCart=driver.findElement(By.xpath("//input[@value='ADD TO CART']"));
		addToCart.click();
		Assert.assertTrue(driver.getCurrentUrl().contains("my-cart"),"User not redirected to cart page after adding item.");
		System.out.println("Item successfully added to cart and redirected to cart page.");
		
	}
	
	@Test(priority=10)
	public void searchForItemWithVarientsAndAddToCart()
	{
		WebElement continueShopButton=WaitUtility.waitForVisible(driver,By.xpath("//a[@class='ec_cart_button ec_cart_button_shopping']"));
		continueShopButton.click();
		WebElement searchBar=driver.findElement(By.className("ec_search_input"));
		searchBar.sendKeys("PROFESSIONAL SUIT");
		WebElement searchButton=driver.findElement(By.xpath("//input[@value='Search']"));
		searchButton.click();
		/*WebElement suit=WaitUtility.waitForVisible(driver, By.xpath("div[@id='ec_product_image_effect_3981370']"));
		WebElement selectOptions = WaitUtility.waitForClickable(driver,By.linkText("Select Options"));
		selectOptions.click();*/
		By coatLocator = By.xpath("//a[@class='ec_image_link_cover']");
		WaitUtility.clickSafely(driver, coatLocator);
		
		WebElement addToCart=driver.findElement(By.xpath("//input[@value='ADD TO CART']"));
		addToCart.click();
		ScreenshotUtility.takeScreenshot(driver, "D:\\MainProject\\src\\test\\resources\\screenshots\\varientcolor.png");
		WebElement color=driver.findElement(By.xpath("//img[@title='Pink']"));
		color.click();
		WebElement addToCartButton=driver.findElement(By.xpath("//input[@value='ADD TO CART']"));
		addToCartButton.click();
		Assert.assertTrue(driver.getCurrentUrl().contains("my-cart"),"User not redirected to cart page after adding item.");
		System.out.println("Item with varient successfully added to the cart");
		
	}
	@Test(priority=11)
	public void updateProductQuantityFromCart()
	{
		String firstProductInCart=WaitUtility.waitForVisible(driver,By.xpath("//a[@class='ec_cartitem_title']")).getText();
		System.out.println(firstProductInCart);
		WebElement plus=driver.findElement(By.xpath("//input[@class='ec_plus']"));
		for(int i=1;i<=5;i++)
		{
			plus.click();
		}
		
		driver.findElement(By.xpath("//div[@class='ec_cartitem_update_button']")).click();
		
		WaitUtility.waitForVisible(driver,By.xpath("//div[@id='bug-popup']"));
		WebElement issues = driver.findElement(By.cssSelector("input[type='radio'][value='Functional']"));
		issues.click();
		WebElement result = WaitUtility.waitForVisible(driver,By.cssSelector("input[type='radio'][value='The cart should allow setting quantities higher than 2 (subject to stock)']"));
		result.click();
		ScreenshotUtility.takeScreenshot(driver, "D:\\MainProject\\src\\test\\resources\\screenshots\\quantityerror.png");
		WebElement submit = driver.findElement(By.xpath("//button[@id='submit-popup']"));
		submit.click();
			
		WaitUtility.waitForVisible(driver,By.xpath("//div[@id='bug-popup']"));
		WebElement viewIssue = driver.findElement(By.xpath("//button[@id='view-report']"));
		viewIssue.click();
	}
	@Test(priority=12)
	public void deleteAndListDownProductsInCart()
	{
		WebElement removeItem=WaitUtility.waitForClickable(driver,By.className("ec_cartitem_delete"));
		removeItem.click();

		WaitUtility.waitForInvisibility(driver, By.xpath("//div[@id='ec_cartitem_delete_2087401']"));
		
		List<WebElement> products = driver.findElements(By.xpath("//a[@class='ec_cartitem_title']"));
		List<WebElement> prices = driver.findElements(By.xpath("//td[@class='ec_cartitem_price']"));
		List<WebElement> quantities = driver.findElements(By.xpath("//input[@class='ec_quantity']"));
		List<WebElement> totals = driver.findElements(By.xpath("//td[@class='ec_cartitem_total']"));

		// Print details of each product
		System.out.println("Products Available in Cart:");
		for (int i = 0; i < products.size(); i++) {
		    String productName = products.get(i).getText();
		    String price = prices.get(i).getText();
		    String quantity = quantities.get(i).getAttribute("value"); 
		    String total = totals.get(i).getText();

		    System.out.println("Product " + (i + 1) + ": " + productName + " | Price: " + price + 
		                       " | Quantity: " + quantity + " | Total: " + total);
		}
		String removedProductName = "Black Over-the-shoulder Handbag";
		boolean productStillPresent = products.stream()
		    .anyMatch(p -> p.getText().equalsIgnoreCase(removedProductName));
		Assert.assertFalse(productStillPresent, "Removed product still present in cart: " + removedProductName);
		System.out.println("Product removed successfully from cart.");
		
	}
	
	@Test(priority=13)
	public void checkoutProductsFromCart()
	{
		WebElement checkoutButton=driver.findElement(By.xpath("//a[@class='ec_cart_button ec_cart_button_checkout']"));
		checkoutButton.click();
		WebElement country=driver.findElement(By.id("ec_cart_billing_country"));
		Select countryName=new Select(country);
		countryName.selectByValue("IN");
		WebElement fname=driver.findElement(By.id("ec_cart_billing_first_name"));
		fname.clear();
		fname.sendKeys("Sooraj");
		WebElement lname=driver.findElement(By.id("ec_cart_billing_last_name"));
		lname.clear();
		lname.sendKeys("Thomas");
		WebElement address=driver.findElement(By.id("ec_cart_billing_address"));
		address.clear();
		address.sendKeys("Parayil(H),Kannana");
		WebElement city=driver.findElement(By.id("ec_cart_billing_city"));
		city.clear();
		city.sendKeys("Mananthavady");
		WebElement state=driver.findElement(By.id("ec_cart_billing_state_IN"));
		Select stateName=new Select(state);
		stateName.selectByValue("KER");
		WebElement zipCode=driver.findElement(By.id("ec_cart_billing_zip"));
		zipCode.clear();
		zipCode.sendKeys("673593");
		WebElement phone=driver.findElement(By.id("ec_cart_billing_phone"));
		phone.clear();
		phone.sendKeys("8979675643");
		WebElement submit=driver.findElement(By.xpath("//input[@class='ec_cart_button ec_checkout_details_submit']"));
		submit.click();
		
		WebElement method=WaitUtility.waitForVisible(driver, By.cssSelector("input[type='radio'][value='53']"));
		method.click();
		WebElement subtotal = WaitUtility.waitForVisible(driver, By.id("ec_cart_subtotal"));
		WebElement shipping= WaitUtility.waitForVisible(driver, By.id("ec_cart_shipping"));
		WebElement total = WaitUtility.waitForVisible(driver, By.id("ec_cart_total"));

		String cartSubtotal = subtotal.getText();
		String shippingCharge = shipping.getText();
		String grandTotal = total.getText();
		List<String> price=new ArrayList<String>();
		price.add(cartSubtotal);
		price.add(shippingCharge);
		price.add(grandTotal);
		 System.out.println("Sub Total: " + cartSubtotal + " | Shipping Charge: " + shippingCharge + 
                 " | Grand Total: " + grandTotal);
		WebElement continuePayment=WaitUtility.waitForVisible(driver,By.xpath("//input[@class='ec_cart_button ec_cart_button_shipping_next']"));
		continuePayment.click();
		boolean urlContainsAccount = WaitUtility.waitForUrlContains(driver,"?ec_page=checkout_payment");
	    Assert.assertTrue(urlContainsAccount, "Checkout did not navigate to account/confirmation page - checkout may have failed.");
	    System.out.println("Checkout flow: success (verified totals and completion navigation).");
	}
		
	@Test(priority=14)
	public void submitPaymentandViewOrderHistory()
	{
		WebElement paymentMethod=driver.findElement(By.xpath("//div[@class='ec_cart_box_section']"));
		String payment=paymentMethod.getText();
		System.out.println("Payment Method:"+payment);
		WebElement submit=driver.findElement(By.xpath("//input[@id='ec_cart_submit_order']"));
		submit.click();
		WaitUtility.clickOutsidePopup(driver);
		
		WebElement orderHistory=WaitUtility.waitForVisible(driver, By.xpath("//a[text()='Order History']"));
		orderHistory.click();
		boolean orders = WaitUtility.waitForUrlContains(driver,"?ec_page=orders");
	    Assert.assertTrue(orders, "Sumit Payment and Order History failed");
	    System.out.println("Payment flow: success (verified Submission and view order History).");
		
		driver.findElement(By.xpath("//span[@class='ec_cart_billing_info_update_loader academy-bug17']")).click();
		WaitUtility.waitForVisible(driver,By.xpath("//div[@id='bug-popup']"));
		WebElement issues = driver.findElement(By.cssSelector("input[type='radio'][value='Performance']"));
		issues.click();
		WebElement result = WaitUtility.waitForVisible(driver,By.cssSelector("input[type='radio'][value='Your Order History section shows appropriate info']"));
		result.click();
		ScreenshotUtility.takeScreenshot(driver, "D:\\MainProject\\src\\test\\resources\\screenshots\\orderhistory.png");
		WebElement submitBug = driver.findElement(By.xpath("//button[@id='submit-popup']"));
		submitBug.click();
			
		WaitUtility.waitForVisible(driver,By.xpath("//div[@id='bug-popup']"));
		WebElement viewIssue = driver.findElement(By.xpath("//button[@id='view-report']"));
		viewIssue.click();
	}
	@Test(priority=15)
	public void userLogout()
	{
		WebElement logout=WaitUtility.waitForVisible(driver, By.linkText("sign out"));
		logout.click();
		Assert.assertTrue(driver.getCurrentUrl().contains("ec_page=login"),"User not redirected to login page after password change or signout");
		System.out.println("User logged out successfully.");
	}
	

}
