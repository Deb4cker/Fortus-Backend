package com.pmnato.fortus.shared.exception.exception_handler;

import com.pmnato.fortus.shared.exception.ApplicationException;
import com.pmnato.fortus.shared.exception.auth_exception.AuthException;
import com.pmnato.fortus.shared.exception.auth_exception.PasswordDoesNotMatchException;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@Order(Ordered.HIGHEST_PRECEDENCE)
public class AuthExceptionHandler extends ApplicationExceptionHandler
{
    @ExceptionHandler(AuthException.class)
    public ResponseEntity<Object> handleAuthException(AuthException ex) {
        return treatedResponse(ex, "Authentication Failed");
    }

    @ExceptionHandler(PasswordDoesNotMatchException.class)
    public ResponseEntity<Object> handlePasswordDoesNotMatchException(PasswordDoesNotMatchException ex) {
        return treatedResponse(ex, "Password Does Not Match");
    }

    @Override
    protected ResponseEntity<Object> treatedResponse(ApplicationException exception, Object cause) {
        return getObjectResponseEntity(cause, HttpStatus.UNAUTHORIZED);
    }
}
