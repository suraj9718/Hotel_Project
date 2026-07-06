package Hotel_Assignment.Hotel_Assignment;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LazyListTest extends BaseTest {

	@Test
	public void loadAndVerifyListItems() {

		System.out.println("STEP 1: Navigate to the Timing Challenges tab");

		driver.findElement(By.xpath("//button[@data-tab='timing']")).click();
		System.out.println(" Timing Challenges tab clicked");

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		System.out.println("STEP 2: Click 'Load More Items' button 3 times");

		// Click "Load More Items" 3 times and wait after each load
		for (int i = 1; i <= 3; i++) {

			System.out.println(" Click Load More Items - Attempt " + i);

			driver.findElement(By.xpath("//button[@data-testid='load-more']")).click();

			int expectedSize = i * 5;

			wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(By.cssSelector("[data-testid^='list-item-']"),
					expectedSize - 1));

			System.out.println(" Items loaded. Expected minimum count: " + expectedSize);
		}

		System.out.println("STEP 3: Verify total number of items");

		List<WebElement> items = driver.findElements(By.cssSelector("[data-testid^='list-item-']"));
		System.out.println(" Total items found: " + items.size());

		Assert.assertEquals(items.size(), 15, "Item count mismatch");
		System.out.println(" Item count verified: 15 items displayed");

		System.out.println("STEP 4: Verify item statuses (ACTIVE / PENDING)");

		boolean hasActive = false;
		boolean hasPending = false;

		int index = 1;
		for (WebElement item : items) {

			WebElement statusSpan = item.findElement(By.cssSelector("span.text-xs"));
			String status = statusSpan.getText().toLowerCase();

			System.out.println(" Item " + index + " status: " + status);

			if (status.contains("active")) {
				hasActive = true;
			}
			if (status.contains("pending")) {
				hasPending = true;
			}

			index++;
		}

		Assert.assertTrue(hasActive, "No ACTIVE item found");
		Assert.assertTrue(hasPending, "No PENDING item found");

		System.out.println(" At least one ACTIVE item found");
		System.out.println(" At least one PENDING item found");
		System.out.println(" Lazy list load and verification completed successfully");
	}

}
