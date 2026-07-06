package Hotel_Assignment.Hotel_Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class DynamicIdTest extends BaseTest {
	@Test
	public void selectItemWithoutUsingDynamicId() {

	

	    System.out.println("STEP 1: Navigate to the Flaky Selectors tab");

	    WebElement flakySelectorsTab = wait.until(
	            ExpectedConditions.elementToBeClickable(
	                    By.xpath("//button[@data-tab='selectors']")
	            )
	    );
	    flakySelectorsTab.click();
	    System.out.println(" Flaky Selectors tab clicked");

	    System.out.println("STEP 2: Click 'Regenerate All IDs' button");

	    WebElement regenerateButton = wait.until(
	            ExpectedConditions.elementToBeClickable(
	                    By.xpath("//button[@data-testid='regenerate-ids']")
	            )
	    );
	    regenerateButton.click();
	    System.out.println(" IDs regenerated successfully");

	    System.out.println("STEP 3: Select the item named 'Beta' (without using ID)");

	    WebElement betaItem = wait.until(
	            ExpectedConditions.elementToBeClickable(
	                    By.xpath("//div[@data-name='Beta']//span[normalize-space()='Beta']/ancestor::div[@data-name='Beta']\r\n"
	                    		+ "")
	            )
	    );
	    betaItem.click();
	    System.out.println(" 'Beta' item clicked");

	    System.out.println("STEP 4: Verify 'Beta' is shown as selected");

	    WebElement selectedBeta = wait.until(
	            ExpectedConditions.visibilityOfElementLocated(
	                    By.xpath("//div[contains(@class,'flex') and contains(@class,'justify-between')]//span[normalize-space()='Beta']")
	            )
	    );

	    Assert.assertTrue(selectedBeta.isDisplayed(),
	            "'Beta' item is not marked as selected");

	    System.out.println(" 'Beta' item is selected");
	    System.out.println(" Dynamic ID handling test passed successfully");
	}

}
