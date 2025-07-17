package com.fridgetracker.fridgetrackerbe.user.port;


import com.fridgetracker.fridgetrackerbe.user.AppUser;

public interface UserRepository {
    /**
     * Saves a new user object to a data store.
     *
     * @param appUser the User object to be saved.
     * @return the saved User object.
     */
    AppUser save(AppUser appUser);
}
