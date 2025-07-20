package com.fridgetracker.fridgetrackerbe.shared;

public interface Translator {

    String VALIDATION_ERROR = "validation.error.message";
    String EMAIL_NOT_UNIQUE = "jakarta.validation.constraints.emailNotUnique.message";
    String RESOURCE_NOT_FOUND = "resource.notFound.message";

    /**
     * Transalte given code to message
     *
     * @param code message code.
     * @return string representing the translated message.
     */
    String toLocale(String code);
}
