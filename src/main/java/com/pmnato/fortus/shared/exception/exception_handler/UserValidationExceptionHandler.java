package com.pmnato.fortus.shared.exception.exception_handler;

import com.pmnato.fortus.shared.exception.ApplicationException;
import com.pmnato.fortus.shared.exception.validation.ValidationException;
import com.pmnato.fortus.shared.exception.validation.user.EmailAlreadyInUseException;
import com.pmnato.fortus.shared.exception.validation.user.InvalidEmailException;
import com.pmnato.fortus.shared.exception.validation.user.InvalidNameException;
import com.pmnato.fortus.shared.exception.validation.user.InvalidPasswordException;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@Order(Ordered.HIGHEST_PRECEDENCE)
public class UserValidationExceptionHandler extends ApplicationExceptionHandler
{
    @ExceptionHandler(EmailAlreadyInUseException.class)
    public ResponseEntity<Object> handleEmailAlreadyExistsException(EmailAlreadyInUseException ex) {
        return treatedResponse(ex, "Invalid email address.");
    }

    @ExceptionHandler(InvalidEmailException.class)
    public ResponseEntity<Object> handleInvalidEmailException(InvalidEmailException ex) {
        return treatedResponse(ex, "Invalid email address.");
    }

    @ExceptionHandler(InvalidNameException.class)
    public ResponseEntity<Object> handleInvalidNameException(InvalidNameException ex) {
        return treatedResponse(ex, "Invalid name.");
    }

    @ExceptionHandler(InvalidPasswordException.class)
    public ResponseEntity<Object> handleInvalidPasswordException(InvalidPasswordException ex) {
        return treatedResponse(ex, "Invalid password.");
    }

    @Override
    protected ResponseEntity<Object> treatedResponse(ApplicationException exception, Object cause) {
        return getObjectResponseEntity(
                exception instanceof ValidationException validationException
                        ? validationException.getErrors()
                        : cause,
                HttpStatus.BAD_REQUEST);
    }
}
