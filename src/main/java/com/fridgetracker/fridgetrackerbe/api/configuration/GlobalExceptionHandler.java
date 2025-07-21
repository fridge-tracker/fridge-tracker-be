package com.fridgetracker.fridgetrackerbe.api.configuration;

import com.fridgetracker.fridgetrackerbe.shared.Translator;
import com.fridgetracker.fridgetrackerbe.shared.exception.BadRequestException;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.lang.NonNull;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@ControllerAdvice
@RequiredArgsConstructor(access = AccessLevel.PACKAGE)
class GlobalExceptionHandler extends ResponseEntityExceptionHandler {
    private static final String ERRORS = "errors";
    private final Translator translator;

    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(@NonNull MethodArgumentNotValidException ex,
                                                                  @NonNull HttpHeaders headers,
                                                                  @NonNull HttpStatusCode status,
                                                                  @NonNull WebRequest request) {
        if (ex.getBindingResult().hasFieldErrors()) {
            return handleWithCustomProblemDetail(ex, headers, status, request);
        }
        return super.handleMethodArgumentNotValid(ex, headers, status, request);
    }


    public ResponseEntity<Object> handleWithCustomProblemDetail(MethodArgumentNotValidException ex, HttpHeaders headers, HttpStatusCode status, WebRequest request) {
        var fieldErrorResponse = FieldErrorResponse.formatProblemDetailsErrors(ex);
        var problemDetail = ProblemDetail.forStatusAndDetail(status, translator.toLocale(Translator.VALIDATION_ERROR));
        problemDetail.setProperty(ERRORS, fieldErrorResponse);
        return handleExceptionInternal(ex, problemDetail, headers, status, request);
    }

    @ExceptionHandler(value = { BadRequestException.class })
    ProblemDetail handleBadRequestException(BadRequestException ex) {
        var message = translator.toLocale(ex.getMessage());
        var problemDetail = ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, message);
        problemDetail.setTitle(HttpStatus.BAD_REQUEST.getReasonPhrase());
        return problemDetail;
    }
}
