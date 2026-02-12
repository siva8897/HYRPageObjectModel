package testCases;

import org.testng.annotations.Test;

import pageObjects.dropH;
import pageObjects.windowH;

public class TC_03Dropdown extends BaseTest {
	
	public windowH win;
	
	public dropH drop;
	
	@Test 
	public void DropdownList() {
		
		BaseDetails();
		
	    win = new windowH(driver);

		win.setlnkItem();
		
		drop =new dropH(driver);
		
		drop.setDropDown();
		
		
		
		
		
		
		
	}

}
