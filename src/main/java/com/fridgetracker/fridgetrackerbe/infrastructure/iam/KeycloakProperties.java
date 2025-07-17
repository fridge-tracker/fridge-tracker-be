package com.fridgetracker.fridgetrackerbe.infrastructure.iam;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@EnableConfigurationProperties(KeycloakProperties.class)
@ConfigurationProperties(prefix = "keycloak")
@Getter
@RequiredArgsConstructor
class KeycloakProperties {
    private final String realm;
    private final String serverUrl;
    private final Application application;

    @RequiredArgsConstructor
    @Getter
    public static class Application {
        private final String clientId;
        private final String clientSecret;
    }


}
