package com.crm.Vcare.OrganizationTest;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import com.crm.Vcare.GenericLibrary.BaseClass;
import com.crm.Vcare.GenericLibrary.Fileutility;
import com.crm.Vcare.GenericLibrary.SeleniumUtility;

import ObjectRepository.Homepage;
import ObjectRepository.OrganizationPage;

public class OrganizationTest extends BaseClass {
	@Test
	public void createorg() throws EncryptedDocumentException, IOException {
		Homepage hp = new Homepage(d);
		hp.getOrgelement().click();

		OrganizationPage op = new OrganizationPage(d);
		op.getPlusicon().click();

		Fileutility f = new Fileutility();
		String name = f.ReaddatafromExcelStringvalue("testingdata", 1, 1);
		op.getOrgname().sendKeys(name);

		op.getPhoneno().sendKeys("9703806359");

		String email = f.ReaddatafromExcelStringvalue("testingdata", 1, 3);
		op.getEmailid().sendKeys(email);

		WebElement address = op.getIndustrydrop();
		String type = f.ReaddatafromExcelStringvalue("testingdata", 1, 14);
		SeleniumUtility sutil = new SeleniumUtility();
		sutil.selectbyvisibletext(address, type);

	}

}
