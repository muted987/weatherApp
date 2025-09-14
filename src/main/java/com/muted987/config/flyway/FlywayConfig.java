package com.muted987.config.flyway;

import org.flywaydb.core.Flyway;
import org.flywaydb.core.api.output.MigrateResult;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.DependsOn;
import org.springframework.context.annotation.Profile;

import javax.sql.DataSource;

@Configuration
@DependsOn("dataSource")
public class FlywayConfig {

    @Bean(initMethod = "migrate")
    @Profile("prod")
    public Flyway prodFlyway(DataSource dataSource){
        System.out.println("Configuring Flyway with datasource: " + dataSource);
        Flyway flyway = Flyway.configure()
                .dataSource(dataSource)
                .baselineOnMigrate(true)
                .baselineVersion("0")
                .validateOnMigrate(true)
                .defaultSchema("weatherapp")
                .outOfOrder(true)
                .load();
        System.out.println("Starting migration");
        MigrateResult migrationQuantity = flyway.migrate();
        System.out.println("Successful migrations - " + migrationQuantity.migrationsExecuted);
        return flyway;
    }

    @Bean(initMethod = "migrate")
    @Profile("test")
    public Flyway testFlyway(DataSource dataSource){
        System.out.println("Configuring Flyway with datasource: " + dataSource);
        Flyway flyway = Flyway.configure()
                .dataSource(dataSource)
                .baselineVersion("0")
                .validateOnMigrate(true)
                .defaultSchema("weatherapp")
                .outOfOrder(true)
                .cleanDisabled(false)
                .load();
        flyway.clean();
        System.out.println("Starting migration");
        MigrateResult migrationQuantity = flyway.migrate();
        System.out.println("Successful migrations - " + migrationQuantity.migrationsExecuted);
        return flyway;
    }

}
