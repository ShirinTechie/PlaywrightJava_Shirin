package tests;

import org.testng.annotations.Test;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import base.BaseTest;

public class LoginTest extends BaseTest {
	@Test
	public void test() {
//		page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		test.info("Navigating to login page");
		page.navigate(
			    "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login",
			    new Page.NavigateOptions().setTimeout(60000)
			);
		
		page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Username")).click();
		page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Username")).fill("Admin");
		page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Password")).click();
		page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Password")).fill("admin123");
		page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Login")).click();
		page.waitForTimeout(5000);
	}
}
