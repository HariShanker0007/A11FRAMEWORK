package pomPack;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class IrctcRegPage {
	WebDriver driver;

	public IrctcRegPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id = "userName")
	private WebElement username;
	
	@FindBy(id = "fullName")
	private WebElement fullname;

	@FindBy(id = "usrPwd")
	private WebElement pwd;
	
	@FindBy(id = "cnfUsrPwd")
	private WebElement cnfpwd;
	
	@FindBy(id = "email")
	private WebElement email;
	
	@FindBy(id = "mobile")
	private WebElement mbNo;
	
	@FindBy(xpath = "//button[.='Submit']")
	private WebElement subBtn;

	public WebElement getUsername() {
		return username;
	}

	public WebElement getFullname() {
		return fullname;
	}

	public WebElement getPwd() {
		return pwd;
	}

	public WebElement getCnfpwd() {
		return cnfpwd;
	}

	public WebElement getEmail() {
		return email;
	}

	public WebElement getMbNo() {
		return mbNo;
	}

	public WebElement getSubBtn() {
		return subBtn;
	}
	
	public void regIrctc(String un,String fn, String pw, String cnfPwd, String email, Long mbNo) {
		getUsername().sendKeys(un);
		getFullname().sendKeys(fn);
		getPwd().sendKeys(pw);
		getCnfpwd().sendKeys(cnfPwd);
		getEmail().sendKeys(email);
		getMbNo().sendKeys(mbNo+"");
//		getSubBtn().click();
	}
	
}
