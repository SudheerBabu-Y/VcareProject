package com.crm.Vcare.GenericLibrary;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import ObjectRepository.Homepage;
import ObjectRepository.LoginPage;

public class BaseClass {
	public static WebDriver d;
	Fileutility fu = new Fileutility();
	SeleniumUtility sutil = new SeleniumUtility();

	@BeforeSuite
	public void databaseconnection() {
		Reporter.log("database connected successfully", true);
	}

	@BeforeTest
	public void launchBrowser() throws IOException {
		d = new ChromeDriver();
		sutil.maximizeBrowser(d);
		sutil.implictwit(d);

		String URL = fu.Readdatafromprperty("url");
		d.get(URL);
		Reporter.log("browser launched successfully", true);

	}

	@BeforeMethod
	public void logintoVcare() throws IOException {
		LoginPage lp = new LoginPage(d);
		String un = fu.Readdatafromprperty("username");
		String pw = fu.Readdatafromprperty("passward");

		lp.logintovcare(d, un, pw);

		Reporter.log("logged in successfully", true);

	}

	@AfterMethod
	public void logout() {
		Homepage hp = new Homepage(d);
		hp.logout(d);
		Reporter.log("logout successfully", true);

	}

	@AfterTest
	public void closeBrowser() {
		sutil.closebrowser(d);
		Reporter.log("browser closed successfully", true);
	}

	@AfterSuite
	public void databasedisconnect() {
		Reporter.log("database disconnected successfully", true);
	}

}
