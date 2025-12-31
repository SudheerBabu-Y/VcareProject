package ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.crm.Vcare.GenericLibrary.SeleniumUtility;

public class Homepage {
	@FindBy(xpath = "//img[@src='themes/softed/images/user.PNG']")
	private WebElement adminicon;

	@FindBy(linkText = "Sign Out")
	private WebElement signoutlink;

	@FindBy(linkText = "Organizations")
	private WebElement orgelement;

	@FindBy(linkText = "Contacts")
	private WebElement contactselement;

	@FindBy(linkText = "Opportunities")
	private WebElement opposelement;

	@FindBy(linkText = "Products")
	private WebElement productele;

	public WebElement getOrgelement() {
		return orgelement;
	}

	public WebElement getContactselement() {
		return contactselement;
	}

	public WebElement getOpposelement() {
		return opposelement;
	}

	public WebElement getProductele() {
		return productele;
	}

	public Homepage(WebDriver d) {
		PageFactory.initElements(d, this);
	}

	public WebElement getAdminicon() {
		return adminicon;
	}

	public WebElement getSignoutlink() {
		return signoutlink;

	}

	// business logic
	public void logout(WebDriver d) {
		Homepage hp = new Homepage(d);
		SeleniumUtility sutil = new SeleniumUtility();
		sutil.mouseHour(d, adminicon);
		hp.getSignoutlink().click();
	}
}
