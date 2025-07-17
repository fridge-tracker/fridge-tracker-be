package com.fridgetracker.fridgetrackerbe.user.model;

import lombok.Builder;

import java.util.StringJoiner;

@Builder
public record UserRegistration(
        String firstName,
        String lastName,
        String email,
        String password,
        String userId
) {
    public UserRegistration withUserId(String userId) {
        return UserRegistration.builder()
                .firstName(firstName)
                .lastName(lastName)
                .email(email)
                .password(password)
                .userId(userId)
                .build();
    }

    @Override
    public String toString() {
        return new StringJoiner(", ", UserRegistration.class.getSimpleName() + "[", "]")
                .add("firstName=" + firstName)
                .add("lastName=" + lastName)
                .add("email=" + email)
                .toString();
    }
}
