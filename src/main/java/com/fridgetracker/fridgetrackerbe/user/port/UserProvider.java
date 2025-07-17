package com.fridgetracker.fridgetrackerbe.user.port;

public interface UserProvider {

    /**
     * Registers a user with the provided informaiton.
     *
     * @param firstname the firstname of the user
     * @param lastname the lastname of the user
     * @param email the email address of the user
     * @param password the password of the user
     * @return a {@link String} representing the user's ID number
     */
    String registerUser(String firstname, String lastname, String email, String password);
}
