package com.fridgetracker.fridgetrackerbe.infrastructure.migrations;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@EnableConfigurationProperties(LiquibaseProperties.class)
@ConfigurationProperties(prefix = "spring.liquibase")
@RequiredArgsConstructor
@Getter
public class LiquibaseProperties {
  private final String changeLog;
  private final String url;
  private final String user;
  private final String password;
}
