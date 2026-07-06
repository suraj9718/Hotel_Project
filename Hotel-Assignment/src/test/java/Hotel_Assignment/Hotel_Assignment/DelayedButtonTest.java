package Hotel_Assignment.Hotel_Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class DelayedButtonTest extends BaseTest {

	@Test
	public void delayedButtonFlow() {

		System.out.println("STEP 1: Navigate to the Timing Challenges tab");

		WebElement timingChallengeTab = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@data-tab='timing']")));
		timingChallengeTab.click();
		System.out.println(" Timing Challenges tab clicked");

		System.out.println("STEP 2: Click Start Process button");

		WebElement startProcessButton = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@data-testid='start-process']")));
		startProcessButton.click();
		System.out.println(" Start Process button clicked");

		System.out.println("STEP 3: Wait for Confirm Action button to become ENABLED");

		WebElement confirmButton = wait.until(driver -> {
			WebElement button = driver.findElement(By.xpath("//button[@data-testid='confirm-button']"));
			return button.isEnabled() ? button : null;
		});

		Assert.assertTrue(confirmButton.isEnabled(), "Confirm Action button is not enabled");

		System.out.println(" Confirm Action button is enabled");

		System.out.println("STEP 4: Click Confirm Action button");
		confirmButton.click();
		System.out.println(" Confirm Action button clicked");

		System.out.println("STEP 5: Verify success message appears");

		WebElement successMessage = wait.until(
				ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@data-testid='success-message']")));

		System.out.println(" Success message displayed");
		System.out.println("SUCCESS MESSAGE TEXT: " + successMessage.getText());
	}

}
