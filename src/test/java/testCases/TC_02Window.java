package testCases;

import org.testng.annotations.Test;

import pageObjects.windowH;

public class TC_02Window extends BaseTest {

	@Test
	public void windowHand() {

		BaseDetails();

		windowH win = new windowH(driver);

		win.setlnkItem();

		win.setDroplnk();

		win.setFname("Puneeth");

	}

}
