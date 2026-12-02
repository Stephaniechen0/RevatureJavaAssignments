package com.week3day1.datetest;

import java.text.SimpleDateFormat;
import java.util.Date;

public class UseSimpleDate {

	public static void main(String[] args) {
		Date date = new Date();
		SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
		String formattedDate = sdf.format(date);
		System.out.println(formattedDate);
	}

}
