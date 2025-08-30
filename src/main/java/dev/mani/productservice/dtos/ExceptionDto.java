package dev.mani.productservice.dtos;

import org.springframework.http.HttpStatus;

import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class ExceptionDto {
	private String errorMessage;
	private HttpStatus status;
}
