package com.fridgetracker.fridgetrackerbe.security;

import lombok.experimental.UtilityClass;

@UtilityClass
public class RequestWhitelist {

    static final String[] WHITELIST = {
            "/error"
    };
    static final String[] POST_WHITELIST = {
            "/v1/users/register"
    };
}
