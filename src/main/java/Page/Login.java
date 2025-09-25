package Page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Login {
public WebDriver driver;
	
	// Locators using page factory
	
		@FindBy(xpath ="//input[@name='email']") WebElement Gmail;
		@FindBy(xpath ="//input[@name='password']") WebElement Pass;
		@FindBy(xpath ="//input[@value='Login']") WebElement Login;
		
		
		//constructor to initialize page factory element
				public Login(WebDriver driver) {
					this.driver=driver;
					PageFactory.initElements(driver, this);
				}
				
				
				//Action
				
				public String heading() {
					return driver.getPageSource();
				}
				
				public void entergmail(String gmail) {
					Gmail.sendKeys(gmail);
				}
				
				public void enterpassword(String pass) {
					Pass.sendKeys(pass);
				}
				
				public void clicklogin() {
					Login.click();
				}
				
}
