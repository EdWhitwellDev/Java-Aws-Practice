package com.EdWhitwellDev.ChatWorld;
// Use this code snippet in your app.
// If you need more information about configurations or implementing the sample
// code, visit the AWS docs:
// https://docs.aws.amazon.com/sdk-for-java/latest/developer-guide/home.html

// Make sure to import the following packages in your code
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import java.security.Key;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.secretsmanager.SecretsManagerClient;
import software.amazon.awssdk.services.secretsmanager.model.GetSecretValueRequest;
import software.amazon.awssdk.services.secretsmanager.model.GetSecretValueResponse;

import java.util.Base64;
import java.util.HashMap;
import java.util.Map;
import com.fasterxml.jackson.databind.ObjectMapper;

public class SecretManager {
    public static Map<String, String> getDbCredentials(String dbCredentialName) {
        String secret = getSecret(dbCredentialName);
        HashMap<Object, Object> credentialsRaw = new HashMap<>();
        System.out.println("Secret: " + secret);
        if (secret != null) {
            try {
                // Parse the JSON secret string
                ObjectMapper objectMapper = new ObjectMapper();
                credentialsRaw = objectMapper.readValue(secret, HashMap.class);
            } catch (Exception e) {
                System.err.println("Error parsing secret: " + e.getMessage());
            }
        } else {
            System.err.println("No secret found for: " + dbCredentialName);
        }

        // Convert HashMap to Map<String, String>
        Map<String, String> credentials = new HashMap<>();
        for (Map.Entry<Object, Object> entry : credentialsRaw.entrySet()) {
            if (entry.getKey() instanceof String && entry.getValue() instanceof String) {
                credentials.put((String) entry.getKey(), (String) entry.getValue());
            } else {
                System.err.println("Invalid key or value type in secret: " + entry);
            }
        }


        return credentials;
    }

    public static Key getJwtSecret() {
        String secretRaw = getSecret("jwtSecret");
        Map<Object, Object> secretMap = new HashMap<>();
        try {
            // Parse the JSON secret string
            ObjectMapper objectMapper = new ObjectMapper();
            secretMap = objectMapper.readValue(secretRaw, HashMap.class);
        } catch (Exception e) {
            System.err.println("Error decoding secret: " + e.getMessage());
        }
        String retrievedSecret = (String) secretMap.get("jwtSecret");
        if (retrievedSecret == null || retrievedSecret.isEmpty()) {
            System.err.println("JWT secret is empty or not found.");
            // Fallback to a default key if the secret is not available
            return Keys.secretKeyFor(SignatureAlgorithm.HS256);
        }
        // decode the secret
        byte[] keyBytes = Base64.getDecoder().decode(retrievedSecret);

        return Keys.hmacShaKeyFor(keyBytes);
    }
    private static String getSecret(String secretName) {

        Region region = Region.of("eu-north-1");
        String secret = null;

        try (// Create a Secrets Manager client
            SecretsManagerClient client = SecretsManagerClient.builder()
            .region(region)
            .build();){

            GetSecretValueRequest getSecretValueRequest = GetSecretValueRequest.builder()
            .secretId(secretName)
            .build();

            GetSecretValueResponse getSecretValueResponse;


            getSecretValueResponse = client.getSecretValue(getSecretValueRequest);
            secret = getSecretValueResponse.secretString();
        } catch (Exception e) {
        throw e;
        }


        // Close the client
        return secret;

    }

}
