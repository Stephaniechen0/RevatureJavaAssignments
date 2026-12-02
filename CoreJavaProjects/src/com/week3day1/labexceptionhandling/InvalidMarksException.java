package com.week3day1.labexceptionhandling;

public class InvalidMarksException extends RuntimeException {
	public InvalidMarksException(String message) {
		super(message);
	}
}
