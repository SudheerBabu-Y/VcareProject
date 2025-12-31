package ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrganizationPage {
     // declaration
	@FindBy(xpath = "//img[@alt='Create Organization...']")
	private WebElement plusicon;

	@FindBy(name = "accountname")
	private WebElement orgname;
	
	@FindBy(name = "industry")
	private WebElement industrydrop;
	
	@FindBy(id = "phone")
	private WebElement phoneno;
	
	@FindBy(id = "email1")
	private WebElement emailid;
	
	@FindBy(name = "bill_street")
	private WebElement billAddress;
	
	@FindBy(name = "ship_street")
	private WebElement shipAddress;
	
	@FindBy(id = "bill_city")
	private WebElement billingCity;
	
	@FindBy(id = "ship_city")
	private WebElement shippingCity;
	
	@FindBy(id = "bill_state")
	private WebElement billingState;
	
	@FindBy(id = "ship_state")
	private WebElement shippingState;
	
	@FindBy(id = "bill_country")
	private WebElement billingCountry;
	
	@FindBy(id = "ship_country")
	private WebElement shippingCountry;
	
	@FindBy(name = "description")
	private WebElement description;

	@FindBy(xpath = "//input[@value='  Save  ']")
	private WebElement saveButton;

	@FindBy(xpath = "//input[@value='  Cancel  ']")
	private WebElement cancelButton;
	
	//initilization

	public WebElement getDescription() {
		return description;
	}

	public WebElement getSaveButton() {
		return saveButton;
	}

	public WebElement getCancelButton() {
		return cancelButton;
	}

	public OrganizationPage(WebDriver d) {
		PageFactory.initElements(d, this);
	}

	public WebElement getPlusicon() {
		return plusicon;
	}

	public WebElement getOrgname() {
		return orgname;
	}

	public WebElement getIndustrydrop() {
		return industrydrop;
	}

	public WebElement getPhoneno() {
		return phoneno;
	}

	public WebElement getEmailid() {
		return emailid;
	}

	public WebElement getBillAddress() {
		return billAddress;
	}

	public WebElement getShipAddress() {
		return shipAddress;
	}

	public WebElement getBillingCity() {
		return billingCity;
	}

	public WebElement getShippingCity() {
		return shippingCity;
	}

	public WebElement getBillingState() {
		return billingState;
	}

	public WebElement getShippingState() {
		return shippingState;
	}

	public WebElement getBillingCountry() {
		return billingCountry;
	}

	public WebElement getShippingCountry() {
		return shippingCountry;
	}

}
