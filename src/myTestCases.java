
//import org.testng.annotations.BeforeTest;
//import org.testng.annotations.Test;
//
//public class myTestCases extends testData {
//
//	loginPage lp;
//
//	@BeforeTest
//	public void mySetup() {
//
//		TheDeafultConfiguration();
//		lp = new loginPage();
//
//	}
//
//	@Test(priority = 1)
//	public void CheckTheLogin() {
//
//		lp.loginTest();
//
//	}
//
//	@Test(priority = 2)
//	public void CheckTheLogout() {
//
//		lp.logoutTest();
//
//	}
//
//}
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class myTestCases extends testData {

	loginPage lp;

	@BeforeClass
	public void mySetup() {
		TheDeafultConfiguration(); // يفتح المتصفح ويجهز Driver
		lp = new loginPage();
	}

	// ✅ يعيد فتح صفحة Login قبل كل Test Case
	@BeforeMethod
	public void goToLoginPage() {
	    if (driver.getCurrentUrl().contains("/dashboard")) return; 
	    driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	}

	// ✅ DataProvider: كل صف يمثل Test Case
	@DataProvider(name = "loginData")
	public Object[][] loginData() {
		return new Object[][] { { "", "", "required" }, // both empty
				{ "Admin", "", "required" }, // empty password
				{ "", "admin123", "required" }, // empty username
				{"","","required"}, // both empty (الثاني)
				{ "Admin", "wrongPass", "invalid" }, // invalid password
				{ "wrongUser", "admin123", "invalid" }, // invalid username
				{ "Admin", "admin123", "success" } // valid login (آخر واحد)
		};
	}

	@Test(dataProvider = "loginData")
	public void CheckLoginScenarios(String username, String password, String expectedResult) {
		lp.login(username, password);

		switch (expectedResult) {
		case "success":
			Assert.assertTrue(lp.isDashboardVisible(), "❌ Expected Dashboard but login failed!");
			break;

		case "required":
			Assert.assertTrue(lp.isRequiredMsgVisible(), "❌ Expected 'Required' message not found!");
			break;

		case "invalid":
			Assert.assertTrue(lp.isInvalidMsgVisible(), "❌ Expected 'Invalid credentials' message not found!");
			break;
		}
	}
}
