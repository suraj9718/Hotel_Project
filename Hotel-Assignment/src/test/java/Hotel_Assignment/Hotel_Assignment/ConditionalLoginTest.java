package Hotel_Assignment.Hotel_Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class ConditionalLoginTest extends BaseTest {

	@Test
	public void verifyAdminAndStandardUserPanels() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		System.out.println("STEPS 1: Navigate to the Flaky Selectors tab");

		WebElement flakySelectorsBtn = wait
				.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[@data-tab='selectors']")));

		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView({block: 'center'});", flakySelectorsBtn);

		wait.until(ExpectedConditions.elementToBeClickable(flakySelectorsBtn)).click();

		System.out.println(" Flaky Selectors tab clicked");

		System.out.println("STEP 2: Login as Admin User");

		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@data-testid='login-admin']"))).click();
		System.out.println(" Admin User login button clicked");

		System.out.println("STEP 3: Wait for Admin dashboard to load");

		WebElement adminPanel = wait.until(
				ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[normalize-space()=' Admin Panel']")));
		Assert.assertTrue(adminPanel.isDisplayed(), "Admin Panel not visible after admin login");

		System.out.println(" Admin Panel is visible");

		System.out.println("STEP 4: Verify Standard Panel is NOT visible for Admin");

		Assert.assertTrue(driver.findElements(By.xpath("//p[normalize-space()='Standard Panel']")).isEmpty(),
				"Standard Panel should NOT be visible for Admin");
		System.out.println(" Standard Panel is not visible for Admin");

		System.out.println("STEP 5: Logout from Admin account");

		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Logout']"))).click();
		System.out.println(" Logged out successfully");

		System.out.println("STEP 6: Login as Standard User");

		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Standard User']")))
				.click();
		System.out.println(" Standard User login button clicked");

		System.out.println("STEP 7: Verify Standard Panel is visible");

		WebElement standardPanel = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//p[normalize-space()='Standard access level']\r\n" + "")));
		Assert.assertTrue(standardPanel.isDisplayed(), "Standard Panel not visible after standard login");

		System.out.println(" Standard Panel is visible");

		System.out.println("STEP 8: Verify Admin Panel is NOT visible for Standard User");

		Assert.assertTrue(driver.findElements(By.xpath("//p[normalize-space()='🔐 Admin Panel']")).isEmpty(),
				"Admin Panel should NOT be visible for Standard User");
		System.out.println(" Admin Panel is not visible for Standard User");

		System.out.println(" Conditional login test passed successfully");
	}
}
