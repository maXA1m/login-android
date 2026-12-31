package com.maxa1m.loginpage;

import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.widget.EditText;
import android.widget.ImageButton;

import androidx.annotation.NonNull;

/**
 * Wires up password visibility toggle behavior for an {@link EditText} and {@link ImageButton}.
 */
final class PasswordToggleHelper {

    private PasswordToggleHelper() {
    }

    static void attach(@NonNull EditText passwordField, @NonNull ImageButton toggleButton) {
        updateState(passwordField, toggleButton, false);
        toggleButton.setOnClickListener(view -> {
            boolean currentlyVisible =
                    passwordField.getTransformationMethod() instanceof HideReturnsTransformationMethod;
            updateState(passwordField, toggleButton, !currentlyVisible);
        });
    }

    private static void updateState(
            @NonNull EditText passwordField,
            @NonNull ImageButton toggleButton,
            boolean visible
    ) {
        int selectionStart = passwordField.getSelectionStart();
        int selectionEnd = passwordField.getSelectionEnd();

        passwordField.setTransformationMethod(
                visible
                        ? HideReturnsTransformationMethod.getInstance()
                        : PasswordTransformationMethod.getInstance()
        );

        if (selectionStart >= 0 && selectionEnd >= 0) {
            passwordField.setSelection(selectionStart, selectionEnd);
        }

        toggleButton.setAlpha(visible ? 1.0f : 0.7f);
        toggleButton.setContentDescription(toggleButton.getContext().getString(
                visible ? R.string.cd_hide_password : R.string.cd_show_password
        ));
    }
}
