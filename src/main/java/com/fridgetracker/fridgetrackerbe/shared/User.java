package com.fridgetracker.fridgetrackerbe.shared;

import lombok.Builder;

@Builder
public record User(String id, String firstName, String lastName, String email) {

}
