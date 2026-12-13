package pl.wsb.socialapi.web;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import pl.wsb.socialapi.post.application.SocialPostNotFoundException;
import pl.wsb.socialapi.post.application.UserProfileNotFoundException;

import java.util.stream.Collectors;

/** Converts application exceptions into consistent HTTP error responses. */
@RestControllerAdvice
public class ApiErrors {

    @ExceptionHandler(SocialPostNotFoundException.class)
    public ProblemDetail socialPostNotFound(SocialPostNotFoundException exception) {
        return ProblemDetail.forStatusAndDetail(
                HttpStatus.NOT_FOUND,
                exception.getMessage()
        );
    }

    @ExceptionHandler(UserProfileNotFoundException.class)
    public ProblemDetail userProfileNotFound(UserProfileNotFoundException exception) {
        return ProblemDetail.forStatusAndDetail(
                HttpStatus.NOT_FOUND,
                exception.getMessage()
        );
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ProblemDetail invalidRequest(MethodArgumentNotValidException exception) {
        String detail = exception.getBindingResult().getFieldErrors().stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .collect(Collectors.joining("; "));

        return ProblemDetail.forStatusAndDetail(
                HttpStatus.BAD_REQUEST,
                detail.isBlank() ? "Request validation failed." : detail
        );
    }
}
