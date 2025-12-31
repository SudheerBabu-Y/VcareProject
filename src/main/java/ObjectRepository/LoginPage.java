package ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

	// declaration
	@FindBy(name = "user_name")
	private WebElement untf;

	@FindBy(name = "user_password")
	private WebElement pwtf;

	@FindBy(id = "submitButton")
	private WebElement lgbut;

	// initialization
	public LoginPage(WebDriver d) {
		PageFactory.initElements(d, this);
	}

	// utilization
	public WebElement getUntf() {
		return untf;
	}

	public WebElement getPwtf() {
		return pwtf;
	}

	public WebElement getLgbut() {
		return lgbut;
	}

	// business logics
	public void logintovcare(WebDriver d, String un, String pw) {
		LoginPage lp = new LoginPage(d);
		lp.getUntf().sendKeys(un);
		lp.getPwtf().sendKeys(pw);
		lp.getLgbut().click();

	}
}