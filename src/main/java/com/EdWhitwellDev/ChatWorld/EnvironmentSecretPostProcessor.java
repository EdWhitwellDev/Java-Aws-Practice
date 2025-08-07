package com.EdWhitwellDev.ChatWorld;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.env.EnvironmentPostProcessor;
import org.springframework.core.env.ConfigurableEnvironment;
import org.springframework.core.env.MapPropertySource;

import java.util.HashMap;
import java.util.Map;
public class EnvironmentSecretPostProcessor implements EnvironmentPostProcessor {

    @Override
    public void postProcessEnvironment(ConfigurableEnvironment environment, SpringApplication application) {

        // Get the active profile
        String activeProfile = environment.getActiveProfiles().length > 0 ? environment.getActiveProfiles()[0] : "default";

        String dbCredentialName; // Default secret name
        if ("aws".equals(activeProfile)) {
            dbCredentialName = "ChatWorldDBLogin"; // Use production secret name
        } else if ("postgres".equals(activeProfile)) {
            dbCredentialName = "ChatWorldDBLoginDev"; // Use development secret name
        } else {
            return;
        }

        Map<String, Object> secretProperties = new HashMap<>();
        Map<String, String> credentials = SecretManager.getDbCredentials(dbCredentialName);

        if (!credentials.isEmpty()) {
            secretProperties.put("spring.datasource.url", "jdbc:postgresql://" + credentials.get("host") + ":" +
                    credentials.get("port") + "/" + credentials.get("dbname"));
            secretProperties.put("spring.datasource.username", credentials.get("username"));
            secretProperties.put("spring.datasource.password", credentials.get("password"));
        } else {
            System.err.println("No credentials found in the secret.");
        }
        System.out.println("Adding properties to environment: " + secretProperties);
        // Add the properties to the environment
        environment.getPropertySources().addFirst(new MapPropertySource("awsSecretProperties", secretProperties));
    }
}
