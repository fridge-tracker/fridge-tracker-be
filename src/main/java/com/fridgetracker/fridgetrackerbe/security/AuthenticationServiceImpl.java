package com.fridgetracker.fridgetrackerbe.security;

import com.fridgetracker.fridgetrackerbe.shared.AuthenticationService;
import com.fridgetracker.fridgetrackerbe.shared.User;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.jwt.JwtClaimNames;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
public class AuthenticationServiceImpl implements AuthenticationService {
    @Override
    public User findCurrentUser() {
        var securityContext = SecurityContextHolder.getContext();
        var authentication = securityContext.getAuthentication();
        if (Objects.nonNull(authentication) && authentication.getPrincipal() instanceof Jwt jwt) {
            return map(jwt);
        }
        return User.builder().build();

    }

    private User map(Jwt jwt) {
        return User.builder()
                .id(jwt.getClaimAsString(JwtClaimNames.SUB))
                .firstName(jwt.getClaimAsString("given_name"))
                .lastName(jwt.getClaimAsString("family_name"))
                .email(jwt.getClaimAsString("email"))
                .build();
    }
}
