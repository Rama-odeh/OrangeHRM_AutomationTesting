//import org.openqa.selenium.By;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.testng.Assert;
//
//public class loginPage extends testData {
//// Method to log in to the application
//	public void loginTest() {
//
//		// Enter email in the email input field
//		driver.findElement(By.name("username")).sendKeys("Admin");
//		// Enter the password in the password input field
//		driver.findElement(By.name("password")).sendKeys("admin123");
//		// Click the "Log In" button to submit the login form
//		driver.findElement(By.className("orangehrm-login-button")).click();
//
//		WebElement dashboardTitle = wait
//				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h6[text()='Dashboard']")));
//		Assert.assertTrue(dashboardTitle.isDisplayed(), "❌ Login failed: Dashboard title not visible!");
//	}
//
//// Method to log out of the application
//	public void logoutTest() {
//
//		// Click on the user dropdown menu
//		WebElement dropdown = wait
//				.until(ExpectedConditions.elementToBeClickable(By.className("oxd-userdropdown-name")));
//		dropdown.click();
//		// Click on the "Logout" option to log out of the application
//		WebElement logoutBtn = wait
//				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[text()='Logout']")));
//		logoutBtn.click();
//
//		WebElement loginTitle = wait
//				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h5[normalize-space()='Login']")));
//		Assert.assertTrue(loginTitle.isDisplayed(), "❌ Logout failed: Login title not visible!");
//	}
//}
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class loginPage extends testData {

    // Locators
    private final By userInput    = By.name("username");
    private final By passInput    = By.name("password");
    private final By loginBtn     = By.cssSelector("button.orangehrm-login-button");
    private final By dashTitle    = By.xpath("//h6[normalize-space()='Dashboard']");
    private final By userDropdown = By.className("oxd-userdropdown-name");
    private final By logoutLink   = By.xpath("//a[normalize-space()='Logout']");
    private final By loginTitle   = By.xpath("//h5[normalize-space()='Login']");
    private final By requiredMsg  = By.cssSelector(".oxd-input-field-error-message");
    private final By invalidMsg   = By.cssSelector(".oxd-alert-content-text");

    // Actions
    public void login(String username, String password) {
        WebElement user = wait.until(ExpectedConditions.visibilityOfElementLocated(userInput));
        user.clear();
        user.sendKeys(username);

        WebElement pass = wait.until(ExpectedConditions.visibilityOfElementLocated(passInput));
        pass.clear();
        pass.sendKeys(password);

        wait.until(ExpectedConditions.elementToBeClickable(loginBtn)).click();
    }

    public void clickUserDropdown() {
        wait.until(ExpectedConditions.elementToBeClickable(userDropdown)).click();
    }

    public void clickLogout() {
        wait.until(ExpectedConditions.elementToBeClickable(logoutLink)).click();
    }

    // Verifications
    public boolean isDashboardVisible() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(dashTitle)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isLoginTitleVisible() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(loginTitle)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isRequiredMsgVisible() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(requiredMsg)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isInvalidMsgVisible() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(invalidMsg)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}

