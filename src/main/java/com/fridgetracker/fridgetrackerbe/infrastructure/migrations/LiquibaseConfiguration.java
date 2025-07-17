package com.fridgetracker.fridgetrackerbe.infrastructure.migrations;

import com.zaxxer.hikari.HikariDataSource;
import liquibase.integration.spring.SpringLiquibase;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;

//@Configuration
@EnableConfigurationProperties(LiquibaseProperties.class)
@RequiredArgsConstructor
public class LiquibaseConfiguration {

    private final LiquibaseProperties liquibaseProperties;
    private final DataSource dataSource;

    @Bean
    public SpringLiquibase liquibase(LiquibaseProperties liquibaseProperties) {
        var liquibase = new SpringLiquibase();
        liquibase.setChangeLog(liquibaseProperties.getChangeLog());
        liquibase.setDataSource(dataSource(liquibaseProperties));
        return liquibase;
    }

    private DataSource dataSource(LiquibaseProperties properties) {
        var dataSource = new HikariDataSource();
        dataSource.setJdbcUrl(properties.getUrl());
        dataSource.setUsername(properties.getUser());
        dataSource.setPassword(properties.getPassword());
        return dataSource;
    }

}
