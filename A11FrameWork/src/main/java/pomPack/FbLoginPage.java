package pomPack;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class FbLoginPage {
	WebDriver driver;

	public FbLoginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(name = "email")
	private WebElement username;

	@FindBy(name = "pass")
	private WebElement password;

	@FindBy(xpath = "//span[.='Log in']")
	private WebElement logBtn;
	
	@FindBy(linkText = "Create new account")
	private WebElement createnewAcc;
	
	public WebElement getCreatenewAcc() {
		return createnewAcc;
	}

	public WebElement getLogBtn() {
		return logBtn;
	}

	public WebElement getUsername() {
		return username;
	}

	public WebElement getPassword() {
		return password;
	}
	
	public void fbLoginMeth(String un, String pw) throws Throwable {
		getUsername().sendKeys(un);
		getPassword().sendKeys(pw);
		getLogBtn().click();
		Thread.sleep(2000);
		getCreatenewAcc().click();
	}
}
