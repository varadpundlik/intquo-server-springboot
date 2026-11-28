package com.example.intquo.flags;

import com.flagsmith.FlagsmithClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FlagsmithConfig {

    /** Server-side environment key ("ser.…"), read from the FLAGSMITH_ENVIRONMENT_KEY env var. */
    @Bean
    public FlagsmithClient flagsmithClient(@Value("${FLAGSMITH_ENVIRONMENT_KEY:}") String environmentKey) {
        if (environmentKey.isBlank()) {
            throw new IllegalStateException("FLAGSMITH_ENVIRONMENT_KEY must be set to a Flagsmith server-side environment key");
        }
        return FlagsmithClient.newBuilder().setApiKey(environmentKey).build();
    }
}
