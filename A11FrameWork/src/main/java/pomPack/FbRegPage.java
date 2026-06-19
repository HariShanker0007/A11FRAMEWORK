package pomPack;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class FbRegPage {
	WebDriver driver;

	public FbRegPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(id = "_R_1cl2p4jikacppb6amH1_")
	private WebElement fisrtName;

	@FindBy(id = "_R_1kl2p4jikacppb6amH1_")
	private WebElement surName;

	@FindBy(id = "_R_6ad8p4jikacppb6amH1_")
	private WebElement mbNo;
	
	@FindBy(id = "_R_clap4jikacppb6amH1_")
	private WebElement pwd;
	


	public WebElement getmbNo() {
		return mbNo;
	}
	
	public WebElement getpwd() {
		return pwd;
	}

	public WebElement getFisrtName() {
		return fisrtName;
	}

	public WebElement getSurName() {
		return surName;
	}
	
	public void regPage(String fn,String sn,String mbNo, String pwd) {
		getFisrtName().sendKeys(fn);
		getSurName().sendKeys(sn);
		getmbNo().sendKeys(mbNo);
		getpwd().sendKeys(pwd);
	}
}
