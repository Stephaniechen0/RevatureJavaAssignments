package com.week3day1.labexceptionhandling;

public class AttendanceShortageException extends Exception{
	public AttendanceShortageException(String message) {
		super(message);
	}
}
