package com.pmnato.fortus.user.service.response;

import com.pmnato.fortus.shared.service.response.Response;

import org.springframework.http.HttpStatus;

public record LoginResponse(String message, HttpStatus httpStatus) implements Response {}
