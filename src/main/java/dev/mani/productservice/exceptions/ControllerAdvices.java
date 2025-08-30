package dev.mani.productservice.exceptions;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import dev.mani.productservice.dtos.ExceptionDto;

@ControllerAdvice
public class ControllerAdvices {

	@ExceptionHandler(EntityNotFoundException.class)
	private ResponseEntity<ExceptionDto> handleNotFoundException(EntityNotFoundException notFoundException) {
		return new ResponseEntity<ExceptionDto>(
				new ExceptionDto(notFoundException.getMessage(), HttpStatus.NOT_FOUND),
				HttpStatus.NOT_FOUND);
	}

	@ExceptionHandler(NotFoundException.class)
	private ResponseEntity<ExceptionDto> handleNotFoundException(NotFoundException notFoundException) {
		return new ResponseEntity<ExceptionDto>(
				new ExceptionDto(notFoundException.getMessage(), HttpStatus.NOT_FOUND),
				HttpStatus.NOT_FOUND);
	}
}
