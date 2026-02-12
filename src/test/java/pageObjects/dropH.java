package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import BasePage.BaseClass;

public class dropH extends BaseClass {

	public dropH(WebDriver driver) {
		super(driver);
		
		PageFactory.initElements(driver, this);
	}
	
	@FindBy (xpath="//a[text()=\"Dropdowns\"]")
	
	WebElement lnkDrop;
	
	
	public void setDropDown() {
		
		lnkDrop.click();
	}
	

}
