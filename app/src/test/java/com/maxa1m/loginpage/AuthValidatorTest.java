package com.maxa1m.loginpage;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/**
 * Fast local JVM unit tests for {@link AuthValidator}.
 */
public class AuthValidatorTest {

    @Test
    public void isValidEmail_acceptsValidAddresses() {
        assertTrue(AuthValidator.isValidEmail("foo@example.com"));
        assertTrue(AuthValidator.isValidEmail("john.doe+demo@sub.example.co.uk"));
        assertTrue(AuthValidator.isValidEmail("  user_1@example-domain.org  "));
    }

    @Test
    public void isValidEmail_rejectsInvalidAddresses() {
        assertFalse(AuthValidator.isValidEmail(null));
        assertFalse(AuthValidator.isValidEmail(""));
        assertFalse(AuthValidator.isValidEmail("   "));
        assertFalse(AuthValidator.isValidEmail("@"));
        assertFalse(AuthValidator.isValidEmail("user@"));
        assertFalse(AuthValidator.isValidEmail("@example.com"));
        assertFalse(AuthValidator.isValidEmail("user@localhost"));
        assertFalse(AuthValidator.isValidEmail("user name@example.com"));
        assertFalse(AuthValidator.isValidEmail("user@.com"));
        assertFalse(AuthValidator.isValidEmail("user@example."));
    }

    @Test
    public void isValidPassword_enforcesMinimumLengthAndNonBlank() {
        assertTrue(AuthValidator.isValidPassword("hello"));
        assertTrue(AuthValidator.isValidPassword("correct horse battery staple"));

        assertFalse(AuthValidator.isValidPassword(null));
        assertFalse(AuthValidator.isValidPassword(""));
        assertFalse(AuthValidator.isValidPassword("1234"));
        assertFalse(AuthValidator.isValidPassword("     "));
    }

    @Test
    public void isValidName_requiresNonBlankText() {
        assertTrue(AuthValidator.isValidName("John"));
        assertTrue(AuthValidator.isValidName("  Mary-Jane  "));

        assertFalse(AuthValidator.isValidName(null));
        assertFalse(AuthValidator.isValidName(""));
        assertFalse(AuthValidator.isValidName("   "));
    }

    @Test
    public void authenticate_recognizesDemoAccountsCaseInsensitively() {
        assertEquals(
                AuthValidator.AuthResult.AUTHENTICATED,
                AuthValidator.authenticate("foo@example.com", "hello")
        );
        assertEquals(
                AuthValidator.AuthResult.AUTHENTICATED,
                AuthValidator.authenticate("  BAR@EXAMPLE.COM ", "world")
        );
    }

    @Test
    public void authenticate_rejectsWrongPasswordForKnownAccount() {
        assertEquals(
                AuthValidator.AuthResult.WRONG_PASSWORD,
                AuthValidator.authenticate("foo@example.com", "wrong-password")
        );
    }

    @Test
    public void authenticate_returnsNewAccountForUnknownValidCredentials() {
        assertEquals(
                AuthValidator.AuthResult.NEW_ACCOUNT,
                AuthValidator.authenticate("alice@example.com", "secret123")
        );
    }

    @Test
    public void authenticate_rejectsMalformedInputs() {
        assertEquals(
                AuthValidator.AuthResult.WRONG_PASSWORD,
                AuthValidator.authenticate("not-an-email", "hello")
        );
        assertEquals(
                AuthValidator.AuthResult.WRONG_PASSWORD,
                AuthValidator.authenticate("foo@example.com", "123")
        );
        assertEquals(
                AuthValidator.AuthResult.WRONG_PASSWORD,
                AuthValidator.authenticate(null, null)
        );
    }
}
