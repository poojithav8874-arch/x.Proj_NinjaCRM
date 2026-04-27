package org.ninjacrm.genericutility;

import java.time.LocalDateTime;
import java.util.UUID;
//import java.time.LocalTime;

public class JavaUtility {
	
	
	/**
	 * This is method is used to capture current 
	 * @return
	 */
	public String timeStamp() {
		
		String time = LocalDateTime.now().toString().replace(":", "-");
		return time;
		
	}
	
	/**
	 * This method is used to generate random string type data
	 * @return
	 */
	
	public String toGenerateRandomData() {
		
		String randomdata = UUID.randomUUID().toString().replaceAll("[^a-zA-A]", "");
		return randomdata;
	}

	public String toGenerateRandom10DigitNumber() {
		// TODO Auto-generated method stub
		return null;
	}
	
	
}
