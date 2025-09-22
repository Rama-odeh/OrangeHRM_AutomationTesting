import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeSuite;

public class testData {

	protected static WebDriver driver;
	protected static WebDriverWait wait;
	String url = "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";

	public testData() {
		if (driver != null && wait == null) {
			wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		}
	}

	@BeforeSuite
	public void setUp() {
		if (driver == null) {
			driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(8));
		}
		if (wait == null) {
			wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		}
	}

	public void TheDeafultConfiguration() {
		driver.get(url);
	}
}