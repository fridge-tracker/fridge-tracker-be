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

    /**
     * Retrieves an AppUser based on the given unique identifier.
     *
     * @param id the unique identifier of the user to retrieve.
     * @return the AppUser associated with the provided userId, or null if no user is found.
     */
    AppUser findByReference(String id);
}
