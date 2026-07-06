package Hotel_Assignment.Hotel_Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class ModalFlowTest extends BaseTest {

	@Test
	public void modalConfirmationFlow() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		System.out.println("STEP 1: Navigate to the Responsive tab");

		WebElement responsiveTab = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@data-tab='responsive']")));
		responsiveTab.click();
		System.out.println(" Responsive tab clicked");

		System.out.println("STEP 2: Click 'Open Modal'");

		WebElement openModalButton = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Open Modal']")));
		openModalButton.click();
		System.out.println(" Open Modal button clicked");

		System.out.println("STEP 3: Wait for modal and click 'Show Details'");

		WebElement showDetailsButton = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Show Details']")));
		showDetailsButton.click();
		System.out.println(" Show Details clicked");

		System.out.println("STEP 4: Click 'Confirm' in the same modal");

		WebElement confirmButton = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Confirm']")));
		confirmButton.click();
		System.out.println(" Confirm button clicked");

		System.out.println("STEP 5: Wait for modal to close");

		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".modal")));
		System.out.println(" Modal is closed");

		System.out.println("STEP 6: Verify result shows 'confirmed'");

		WebElement result = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//div[contains(normalize-space(),'Result: confirmed')]")));

		Assert.assertTrue(result.isDisplayed(), "Confirmation result not displayed");
		System.out.println(" Result confirmed is displayed");

		System.out.println(" Modal confirmation flow test passed successfully");
	}
}
