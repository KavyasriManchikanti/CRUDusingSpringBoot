package com.crud.demo;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class ExceptionHandling {
	@ExceptionHandler(studentNotFoundException.class)
	public ResponseEntity<String> handleStudentNotFound(studentNotFoundException ex) {
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.NOT_FOUND);
    }
	@ExceptionHandler(invalidStudentdata.class)
    public ResponseEntity<String> handleInvalidStudentData(invalidStudentdata ex) {
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.BAD_REQUEST);
    }
	
	@ExceptionHandler(NoSuchStudentPresent.class)
    public ResponseEntity<String> handleStudentNotFound(
    		NoSuchStudentPresent ex) {

        return new ResponseEntity<>(ex.getMessage(), HttpStatus.NOT_FOUND);
    }
}
