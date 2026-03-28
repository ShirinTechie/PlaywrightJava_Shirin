package tests;

import org.testng.annotations.Test;

import base.BaseTest;

public class SecondTest extends BaseTest {
	
	@Test
	public void verifyTitle() {
		page.navigate("https://www.w3schools.com/");
		// Optional: Handle cookie popup
		if (page.isVisible("button:has-text('Accept all')")) {
			page.click("button: has-text('Accept all')");
		}
		System.out.println("The page title is:" + page.title());
		page.waitForTimeout(5000);
		browser.close();
	}

	public static void main(String[] args) {

	}

}
