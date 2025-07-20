package com.fridgetracker.fridgetrackerbe.shared;

public interface AuthenticationService {

    /**
     * Retrieve data of the authenticated user.
     *
     * @return user data
     */
    User findCurrentUser();
}
