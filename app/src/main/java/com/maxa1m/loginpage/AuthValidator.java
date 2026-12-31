package com.maxa1m.loginpage;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;

/**
 * Pure-Java input validation and demo authentication logic for the Login and Register screens.
 */
public final class AuthValidator {

    public static final int MIN_PASSWORD_LENGTH = 5;

    private static final Pattern EMAIL_PATTERN = Pattern.compile(
            "^[A-Za-z0-9+_.-]+@[A-Za-z0-9-]+(?:\\.[A-Za-z0-9-]+)+$"
    );

    private static final Map<String, String> DEMO_CREDENTIALS;

    static {
        Map<String, String> credentials = new HashMap<>();
        credentials.put("foo@example.com", "hello");
        credentials.put("bar@example.com", "world");
        DEMO_CREDENTIALS = Collections.unmodifiableMap(credentials);
    }

    public enum AuthResult {
        AUTHENTICATED,
        WRONG_PASSWORD,
        NEW_ACCOUNT
    }

    private AuthValidator() {
    }

    public static boolean isValidEmail(@Nullable String email) {
        if (email == null) {
            return false;
        }
        String trimmed = email.trim();
        return !trimmed.isEmpty() && EMAIL_PATTERN.matcher(trimmed).matches();
    }

    public static boolean isValidPassword(@Nullable String password) {
        return password != null
                && password.length() >= MIN_PASSWORD_LENGTH
                && !password.trim().isEmpty();
    }

    public static boolean isValidName(@Nullable String name) {
        return name != null && !name.trim().isEmpty();
    }

    @NonNull
    public static AuthResult authenticate(@Nullable String email, @Nullable String password) {
        if (!isValidEmail(email) || !isValidPassword(password)) {
            return AuthResult.WRONG_PASSWORD;
        }
        String normalizedEmail = email.trim().toLowerCase(Locale.ROOT);
        String expectedPassword = DEMO_CREDENTIALS.get(normalizedEmail);
        if (expectedPassword == null) {
            return AuthResult.NEW_ACCOUNT;
        }
        return expectedPassword.equals(password)
                ? AuthResult.AUTHENTICATED
                : AuthResult.WRONG_PASSWORD;
    }
}
