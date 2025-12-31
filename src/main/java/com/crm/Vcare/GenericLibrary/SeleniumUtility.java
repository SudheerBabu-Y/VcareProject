package com.crm.Vcare.GenericLibrary;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class SeleniumUtility {
	/**
	 * 
	 * @param driver
	 */
	public void maximizeBrowser(WebDriver d) {
		d.manage().window().maximize();
	}

	/**
	 * 
	 * @param driver
	 */
	public void implictwit(WebDriver d) {
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	}

	/**
	 * 
	 * @param driver
	 * @param URL
	 */
	public void navtoapp(WebDriver d, String URL) {
		d.get(URL);
	}

	/**
	 * 
	 * @param driver
	 * @param element
	 * @param address
	 */
	public void mouseHour(WebDriver d, WebElement address) {
		Actions a = new Actions(d);
		a.moveToElement(address).perform();
	}

	/**
	 * 
	 * @param driver
	 */
	public void closebrowser(WebDriver d) {
		d.quit();
	}
	/**
	 * 
	 * @param address
	 * @param text
	 */
	public void selectbyvisibletext(WebElement address,String text) {
		Select s=new Select(address);
		s.selectByVisibleText(text);
	}

}
