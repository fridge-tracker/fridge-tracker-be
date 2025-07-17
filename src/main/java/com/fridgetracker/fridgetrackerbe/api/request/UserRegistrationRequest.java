package com.fridgetracker.fridgetrackerbe.api.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.util.StringJoiner;

public record UserRegistrationRequest(
        @NotBlank
        @Size(max = 40, message = "{jakarta.validation.constraints.Size.message.firstName}")
        String firstName,
        @NotBlank
        @Size(max = 40, message = "{jakarta.validation.constraints.Size.message.lastName}")
        String lastName,
        @NotBlank
        @Email
        String email,
        @NotBlank
        String password
) {
    @Override
    public String toString() {
        return new StringJoiner(", ", UserRegistrationRequest.class.getSimpleName() + "[", "]")
                .add("firstName='" + firstName + "'")
                .add("lastName='" + lastName + "'")
                .add("email='" + email + "'")
                .toString();
    }
}
