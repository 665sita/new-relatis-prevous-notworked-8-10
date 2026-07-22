package com.relatis.admin.infrastructure.configuration;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.module.SimpleModule;
import com.fasterxml.jackson.databind.deser.std.StdDeserializer;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import java.io.IOException;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Jackson configuration for custom deserialization of boolean values.
 * Allows deserializing "1", "0", 1, 0 as true/false respectively.
 */
@Configuration
public class JacksonConfig {

    /**
     * Custom deserializer for Boolean fields to accept numeric and string values
     */
    public static class LenientBooleanDeserializer extends StdDeserializer<Boolean> {
        public LenientBooleanDeserializer() {
            super(Boolean.class);
        }

        @Override
        public Boolean deserialize(JsonParser p, DeserializationContext ctxt) throws IOException {
            String value = p.getValueAsString();
            
            if (value == null || value.isEmpty()) {
                return false;
            }
            
            // Handle string values: "true", "1"
            if ("true".equalsIgnoreCase(value) || "1".equals(value) || "yes".equalsIgnoreCase(value)) {
                return true;
            }
            
            // Handle false values: "false", "0"
            if ("false".equalsIgnoreCase(value) || "0".equals(value) || "no".equalsIgnoreCase(value)) {
                return false;
            }
            
            // Default to false for unknown values
            return false;
        }
    }

    @Bean
    public ObjectMapper objectMapper() {
        ObjectMapper mapper = new ObjectMapper();
        
        // Configure Jackson to be more lenient with boolean deserialization
        SimpleModule module = new SimpleModule();
        module.addDeserializer(Boolean.class, new LenientBooleanDeserializer());
        module.addDeserializer(boolean.class, new LenientBooleanDeserializer());
        
        mapper.registerModule(module);
        mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        
        return mapper;
    }
}
