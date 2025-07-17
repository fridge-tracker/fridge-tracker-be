package com.fridgetracker.fridgetrackerbe.infrastructure.iam;

import com.fridgetracker.fridgetrackerbe.user.exception.DuplicateEmailException;
import com.fridgetracker.fridgetrackerbe.user.port.UserProvider;
import jakarta.ws.rs.WebApplicationException;
import lombok.extern.slf4j.Slf4j;
import org.keycloak.admin.client.CreatedResponseUtil;
import org.keycloak.admin.client.Keycloak;
import org.keycloak.admin.client.resource.UsersResource;
import org.keycloak.representations.idm.CredentialRepresentation;
import org.keycloak.representations.idm.UserRepresentation;
import org.springframework.stereotype.Component;
import com.fridgetracker.fridgetrackerbe.shared.Translator;

import java.util.List;

@Component
@Slf4j
public class UserProviderImpl implements UserProvider {

    private final Keycloak keycloak;
    private final String realm;
    private final String VERIFY_EMAIL = "VERIFY_EMAIL";

    UserProviderImpl(Keycloak keycloak, KeycloakProperties keycloakProperties) {
        this.keycloak = keycloak;
        this.realm = keycloakProperties.getRealm();

    }

    @Override
    public String registerUser(String firstname, String lastname, String email, String password) {
        var user = from(firstname, lastname, email, password);
        var userId = createUser(user);
        sendVerifyEmail(user);
        return userId;
    }

    private UserRepresentation from(String firstname, String lastname, String email, String password) {
        var user = new UserRepresentation();
        user.setFirstName(firstname);
        user.setLastName(lastname);
        user.setEmail(email);
        user.setRequiredActions(List.of(VERIFY_EMAIL));
        user.setEnabled(true);
        user.setCreatedTimestamp(System.currentTimeMillis());
        user.setCredentials(List.of(from(password)));
        user.setUsername(email);
        return user;
    }

    private CredentialRepresentation from(String password) {
        var credentials = new CredentialRepresentation();
        credentials.setValue(password);
        credentials.setTemporary(false);
        credentials.setType("password");
        return credentials;
    }

    String createUser(UserRepresentation user) {
        var usersResource = usersResource(user);

        try {
            var response = usersResource.create(user);
            return CreatedResponseUtil.getCreatedId(response);
        } catch (WebApplicationException ex) {
            var status = ex.getResponse().getStatus();
            log.warn("Failed to retrieve successful response from Keycloak: {}", status);
            if (status == 409) {
                throw new DuplicateEmailException(Translator.EMAIL_NOT_UNIQUE);
            }
            throw ex;
        }
    }
    private void sendVerifyEmail(UserRepresentation user) {
        var usersResource = usersResource(user);
        var userId = usersResource.search(user.getUsername()).getFirst().getId();
        usersResource.get(userId).sendVerifyEmail();
    }

    private UsersResource usersResource(UserRepresentation user){
        var realmResource = keycloak.realm(realm);
        return realmResource.users();
    }




}
