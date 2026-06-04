package com.springbootstartertemplate.exception.handler;

import java.util.Set;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import com.springbootstartertemplate.exception.AppException;
import com.springbootstartertemplate.exception.ValidationException;
import com.springbootstartertemplate.response.ResponseCode;
import com.springbootstartertemplate.response.ResponseError;

@RestControllerAdvice
public class AppExceptionHandler extends ResponseEntityExceptionHandler {

    @Autowired
    private MessageSource messageSource;

    @ExceptionHandler(AppException.class)
    public ResponseEntity<ResponseError> handleAppException(final AppException exception) {
        ResponseError responseError = new ResponseError(exception.getResponseCode(), exception.getMessage());
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .headers(jsonHeaders())
                .body(responseError);
    }

    @ExceptionHandler(ValidationException.class)
    public ResponseEntity<ResponseError> handleValidationException(final ValidationException exception) {
        logger.error("Validation error: " + exception.getMessage(), exception);
        ResponseError error = new ResponseError();
        error.setCode(exception.getResponseCode());
        error.setMessage(translate(exception.getMessage()));
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .headers(jsonHeaders())
                .body(error);
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ResponseError> handleConstraintViolationException(
            final ConstraintViolationException exception) {
        logger.error("Constraint violation: " + exception.getMessage(), exception);
        Set<ConstraintViolation<?>> violations = exception.getConstraintViolations();
        StringBuilder message = new StringBuilder();
        for (ConstraintViolation<?> v : violations) {
            message.append(v.getPropertyPath()).append(": ").append(v.getMessage()).append("; ");
        }
        ResponseError error = new ResponseError(ResponseCode.ERROR.getCode(), message.toString());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .headers(jsonHeaders())
                .body(error);
    }

    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<String> handleAccessDeniedException(final AccessDeniedException exception) {
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(exception.getMessage());
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ResponseError> handleException(final Exception exception) {
        logger.error("Unhandled error: " + exception.getMessage(), exception);
        ResponseError error = new ResponseError(ResponseCode.ERROR.getCode(), ResponseCode.ERROR.getMessage());
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
    }

    private String translate(String key, Object... args) {
        return messageSource.getMessage(key, args, key, LocaleContextHolder.getLocale());
    }

    private HttpHeaders jsonHeaders() {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        return headers;
    }
}
