package com.example.javademo;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * Binds {@code app.*} from {@code application.yaml} (e.g. {@code connection-string} → {@code connectionString}).
 * Do not use {@code @Value} on the same fields — let this type handle binding.
 */
@Component
@ConfigurationProperties(prefix = "app")
public class ConnectionSettings {

    private String connectionString;
    private int connectionTimeout;

    public String getConnectionString() {
        return connectionString;
    }

    public void setConnectionString(String connectionString) {
        this.connectionString = connectionString;
    }

    public int getConnectionTimeout() {
        return connectionTimeout;
    }

    public void setConnectionTimeout(int connectionTimeout) {
        this.connectionTimeout = connectionTimeout;
    }
}
