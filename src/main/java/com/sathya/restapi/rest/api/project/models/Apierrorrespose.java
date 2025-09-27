package com.sathya.restapi.rest.api.project.models;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class Apierrorrespose {
	private String message;
	private LocalDateTime dateTime;
	private int statuscode;
		
	}
