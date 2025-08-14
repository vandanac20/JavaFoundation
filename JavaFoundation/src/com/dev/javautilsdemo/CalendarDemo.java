package com.dev.javautilsdemo;

import java.util.Calendar;

public class CalendarDemo {

	public static void main(String[] args) {
		Calendar cal= Calendar.getInstance();
		System.out.println(cal.getTime());
		
		cal.set(Calendar.YEAR, 2023);
		cal.set(Calendar.MONTH, Calendar.DECEMBER);
		cal.set(Calendar.DAY_OF_MONTH, 25);
		
		System.out.println(cal.getTime());
		
		System.out.println("****************************");
		
		System.out.println(cal.get(Calendar.YEAR));
		System.out.println(cal.get(Calendar.MONTH));
		System.out.println(cal.get(Calendar.DAY_OF_MONTH));
		
		System.out.println("****************************");
		
		cal.add(Calendar.YEAR,1);
		System.out.println(cal.getTime());
		cal.add(Calendar.MONTH,1);
		System.out.println(cal.getTime());
		cal.add(Calendar.DAY_OF_MONTH,7);
		System.out.println(cal.getTime());
		

	}

}
