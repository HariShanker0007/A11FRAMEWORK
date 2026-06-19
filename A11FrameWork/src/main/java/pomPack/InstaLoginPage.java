package pomPack;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class InstaLoginPage {

	WebDriver driver;

	public InstaLoginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(name = "email")
	private WebElement username;

	@FindBy(name = "pass")
	private WebElement password;
	
	@FindBy(xpath = "//span[.='Log in']")
	private WebElement logBtn;

	public WebElement getLogBtn() {
		return logBtn;
	}

	public WebElement getUsername() {
		return username;
	}

	public WebElement getPassword() {
		return password;
	}
	
	public void instaLoginMeth(String un, String pw) {
		getUsername().sendKeys(un);
		getPassword().sendKeys(pw);
		getLogBtn().click();
	}
	
}
