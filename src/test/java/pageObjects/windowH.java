package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import BasePage.BaseClass;

public class windowH extends BaseClass {

	public windowH(WebDriver driver) {
		super(driver);
		
		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy (xpath="//a[text()=\"Selenium Practice\"]")
	
	WebElement lnkItem;
	
	@FindBy (xpath="//a[text()=\"Window Handles\"]")
	
	WebElement lnkDrop;
	
	@FindBy (id="name")
	
	WebElement txtFname;
	
	@FindBy (id="newWindowBtn")
	
	WebElement butWindow;
	
	
	
	public void setlnkItem() {
		
		lnkItem.click();
	}
	
	public void setDroplnk() {
		
		lnkDrop.click();
	}
	
	public void setFname(String fName) {
		
		txtFname.sendKeys(fName);
	}
	
	

}
