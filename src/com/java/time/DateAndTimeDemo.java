/**
 * 
 */
package com.java.time;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZonedDateTime;
import java.time.temporal.TemporalAdjuster;
import java.util.Date;

/**
 * 
 */
public class DateAndTimeDemo {

	private static final String FRIDAY = null;
	/**
	 * @param args
	 */
	public static void main(String[] args) {
	 displayCurrentDate8to17();
	 
	 Object customer;
	 LocalDate customerBirthday = ((Object) customer).loadBirthdayFromDatabase();
	   LocalDate today = LocalDate.now();
	   if (customerBirthday.equals(today)) {
	     LocalDate specialOfferExpiryDate = today.plusWeeks(2).with(next(FRIDAY));
	     ((Object) customer).sendBirthdaySpecialOffer(specialOfferExpiryDate);
	   }


	}
  private static TemporalAdjuster next(String friday2) {
		// TODO Auto-generated method stub
		return null;
	}
  private static void displayCurrentDate8to17() {
		
		
		// older approach 
		
		Date currentDate=new Date();
		
		System.out.println("current date-->" +currentDate.getDate());
		
		// new way 
		
		LocalDate localDate=LocalDate.now();
		LocalTime localTime=LocalTime.now();
		LocalDateTime localDateTime=LocalDateTime.now();
		
		System.out.println("Local Date-->" +localDate);
		System.out.println("Local Time-->" +localTime);
		System.out.println("LocalDateTime-->" +localDateTime);
		
		ZonedDateTime time=ZonedDateTime.now();
		
		// some more methods in the Time Package 
		
		System.out.println("local get year -->" +localDate.getYear());
		System.out.println("local get time-->" +localDate.getMonth());
		//System.out.println("Time Zone-->" +localTime.);
		  
		
		
		
		
		
		
		
		
	}
	
	

}
