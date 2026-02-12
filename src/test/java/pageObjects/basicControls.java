package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import BasePage.BaseClass;

public class basicControls extends BaseClass {

	public basicControls(WebDriver driver) {
		super(driver);

		PageFactory.initElements(driver, this);
	}

	@FindBy(id = "firstName")

	WebElement txtFirstName;

	@FindBy(id = "lastName")

	WebElement txtLastName;

	@FindBy(id = "femalerb")

	WebElement rbFemale;

	@FindBy(id = "englishchbx")

	WebElement cbClick;

	@FindBy(id = "email")

	WebElement txtEmail;

	@FindBy(id = "password")

	WebElement txtPassword;

	@FindBy(id = "registerbtn")

	WebElement btnReg;

	@FindBy(xpath = "//label[text()=\"Registration is Successful\"]")

	WebElement message;

	public void setFirstName(String firstName) {

		txtFirstName.sendKeys(firstName);
	}

	public void setLastName(String lastName) {

		txtLastName.sendKeys(lastName);
	}

	public void setRadioButton() {

		rbFemale.click();

	}

	public void clickCheckBox() {

		cbClick.click();
	}

	public void setEmail(String email) {

		txtEmail.sendKeys(email);
	}

	public void setPassword(String password) {

		txtPassword.sendKeys(password);
	}

	public void RegButton() {

		btnReg.click();
	}

	public String getMessage() {
		return message.getText();

	}
	
	

}
