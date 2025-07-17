package com.fridgetracker.fridgetrackerbe.user.exception;

import com.fridgetracker.fridgetrackerbe.shared.exception.BadRequestException;

public class DuplicateEmailException extends BadRequestException {

    public DuplicateEmailException(String message) {
        super(message);
    }
}
