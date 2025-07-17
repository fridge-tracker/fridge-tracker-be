package com.fridgetracker.fridgetrackerbe.user;

import com.fridgetracker.fridgetrackerbe.user.model.UserRegistration;

public interface UserService {

    /**
     * Registers a new user based on the provided registration command.
     *
     * @param command {@link UserRegistration command} containing the user's information.
     */
    void register(UserRegistration command);
}
