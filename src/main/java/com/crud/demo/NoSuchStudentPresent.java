package com.crud.demo;

public class NoSuchStudentPresent extends RuntimeException{
	public NoSuchStudentPresent(String message) {
		super(message);
	}
}
