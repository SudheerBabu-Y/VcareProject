package com.crm.Vcare.practice;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.crm.Vcare.GenericLibrary.BaseClass;
import com.crm.Vcare.GenericLibrary.ListenerImplementation;

import ObjectRepository.Homepage;

@Listeners(ListenerImplementation.class)
public class Demo extends BaseClass {

	@Test
	public void create() {

		Homepage hp = new Homepage(d);
		hp.getProductele().click();
		hp.getOpposelement().click();

		hp.getOrgelement().click();
		Assert.fail();
//		hp.getContactselement().click();
//	

	}

}
