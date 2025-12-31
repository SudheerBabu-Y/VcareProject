package com.crm.Vcare.GenericLibrary;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

/**
 * this is java utility class.
 */
public class JavaUtility {

	/**
	 * this method is used for generating random numbers.
	 * 
	 * @return
	 */
	public int generateRandomNumber() {
		Random random = new Random();
		int value = random.nextInt(50);
		return value;
	}

	/**
	 * this method is used to getting the date and time.
	 * 
	 * @param pattern
	 * @return
	 */

	public String getDateAndTime(String pattern) {
		Calendar cal = Calendar.getInstance();
		Date d = cal.getTime();
		SimpleDateFormat sdf = new SimpleDateFormat(pattern);
		String value = sdf.format(d);
		return value;
	}
}
