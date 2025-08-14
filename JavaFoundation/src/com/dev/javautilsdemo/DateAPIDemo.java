package com.dev.javautilsdemo;

import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.util.Date;

public class DateAPIDemo {

	public static void main(String[] args) {
		Date now = new Date();
		System.out.println(now);

		Date specificDate= new Date(140820250000L);
		System.out.println(specificDate);
		
		System.out.println(now.getDay());
		System.out.println(now.getMonth());
		System.out.println(now.getYear());
		System.out.println(now.getDate());
		System.out.println(now.getHours());
		System.out.println(now.getMinutes());
		System.out.println(now.getSeconds());
		
		System.out.println(now.after(specificDate));
		System.out.println(now.before(specificDate));
		
		System.out.println("*****************************");
		
		SimpleDateFormat d= new SimpleDateFormat("dd-mm-yyyy hh:mm:ss");
		String fd=d.format(new Date());
		System.out.println(fd);
		
		System.out.println("*****************************");
		LocalDateTime l= LocalDateTime.now();
		System.out.println(l);

	}

}
