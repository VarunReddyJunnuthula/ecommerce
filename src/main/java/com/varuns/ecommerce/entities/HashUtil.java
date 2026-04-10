package com.varuns.ecommerce.entities;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.UUID;

/**
 * Simple Hash Utility to generate a unique resourceId based on class + input string.
 */
public class HashUtil {

    /**
     * Generates a deterministic hash string (SHA-256 based) using class name + input field.
     * This ensures the resourceId is unique and consistent for the same input.
     */
    public static String generateHashString(Class<?> clazz, String input) {
        if (input == null || input.isBlank()) {
            // Fallback if field is null/empty
            return UUID.randomUUID().toString();
        }

        try {
            String combined = clazz.getSimpleName() + ":" + input.trim();

            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hashBytes = digest.digest(combined.getBytes(StandardCharsets.UTF_8));

            // Convert bytes to hex string (shorter and URL-friendly)
            StringBuilder hexString = new StringBuilder();
            for (byte b : hashBytes) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) hexString.append('0');
                hexString.append(hex);
            }

            // Return first 36 characters to match UUID length style
            String hash = hexString.toString();
            return hash.length() > 36 ? hash.substring(0, 36) : hash;

        } catch (NoSuchAlgorithmException e) {
            // Fallback to random UUID if hashing fails
            return UUID.randomUUID().toString();
        }
    }
}