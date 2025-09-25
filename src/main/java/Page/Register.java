package Page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class Register {

	public WebDriver driver;
	
	// Locators using page factory
	
		@FindBy(xpath ="//input[@name='firstname']") WebElement Firstname;
		@FindBy(xpath ="//input[@name='lastname']") WebElement Lastname;
		@FindBy(xpath ="//input[@name='email']") WebElement Email;
		@FindBy(xpath ="//input[@name='telephone']") WebElement Phone;
		@FindBy(xpath ="//input[@name='password']") WebElement Password;
		@FindBy(xpath ="//input[@name='confirm']") WebElement Confpass;
		@FindBy(xpath ="//label[text()='Yes']") WebElement Yes;
		@FindBy(xpath ="//label[text()='I have read and agree to the ']") WebElement Iagree;
		@FindBy(xpath ="//input[@value='Continue']") WebElement Continue;
		@FindBy(xpath = "//img[@class='figure-img img-fluid m-0 default']")WebElement Logo;
		
		
		
		
		//constructor to initialize page factory element
		public Register(WebDriver driver) {
			this.driver=driver;
			PageFactory.initElements(driver, this);
		}
		
		
		
		//Action
		
		public void enterfirstname(String firstname) {
			Firstname.sendKeys(firstname);
		}
		
		public void enterlastname(String lastname) {
			Lastname.sendKeys(lastname);
		}
		
		public void entermail(String email) {
			Email.sendKeys(email);
		}
		
		public void enterphonenumber(String phone) {
			Phone.sendKeys(phone);
		}
		
		public void enterpassword(String password) {
			Password.sendKeys(password);
		}
		public void enterconfpass(String confpass) {
			Confpass.sendKeys(confpass);
		}
		public void clicksubscribe() {
			Yes.click();
		}
		
		public void clickagree() {
			Iagree.click();
		}
		
		
		
		public void clickcontinue() {
			
			Continue.click();
			
		}
		
		public Boolean logovisible() {
			return Logo.isDisplayed();
		}
		
		
		
}
