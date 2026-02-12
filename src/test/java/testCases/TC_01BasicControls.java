package testCases;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import pageObjects.basicControls;

public class TC_01BasicControls extends BaseTest {

	@Test
	public void BasicControlDetals() {

		BaseDetails();

		basicControls bc = new basicControls(driver);

		bc.setFirstName("Tom");

		bc.setLastName("Latham");

		bc.setRadioButton();

		bc.setEmail("Tom@gmail.com");

		bc.setPassword("Test@1234");

		bc.RegButton();

		SoftAssert sa = new SoftAssert();

		bc.getMessage();

		sa.assertEquals(bc.getMessage(), "Registration is Successful");

	}

}
