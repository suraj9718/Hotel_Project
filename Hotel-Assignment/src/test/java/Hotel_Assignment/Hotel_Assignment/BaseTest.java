package Hotel_Assignment.Hotel_Assignment;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.JavascriptExecutor;

public class BaseTest {

	protected WebDriver driver;
	protected WebDriverWait wait;

	@BeforeMethod
	public void setUp() {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.manage().window().maximize();

		driver.get("https://claude.ai/public/artifacts/1e02a9a5-4f20-4f19-a7ba-6c3f16c6eab9");

		wait = new WebDriverWait(driver, Duration.ofSeconds(5));

		wait.until(driver -> driver.findElements(By.xpath("//iframe[@title='Claude content']")).size() > 0);

		driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@title='Claude content']")));
	}

	@AfterMethod
	public void tearDown() {
		driver.quit();
	}
}
