package com.fridgetracker.fridgetrackerbe.api.configuration;

import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;

import java.util.Set;
import java.util.stream.Collectors;

public record FieldErrorResponse(
        String name,
        Set<String> messages
) {

    public static FieldErrorResponse of(String name, Set<String> messages){
        return new FieldErrorResponse(name, messages);
    }

    public static Set<FieldErrorResponse> formatProblemDetailsErrors(MethodArgumentNotValidException ex) {
        return ex.getBindingResult().getFieldErrors().stream().collect(Collectors.groupingBy(FieldError::getField)).entrySet().stream().map(stringListEntry -> {
            var name = stringListEntry.getKey();
            var messages = stringListEntry.getValue();
            return of(name, messages.stream().map(FieldError::getDefaultMessage).collect(Collectors.toSet()));
        }).collect(Collectors.toSet());
    }
}
