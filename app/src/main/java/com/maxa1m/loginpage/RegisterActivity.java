package com.maxa1m.loginpage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.snackbar.Snackbar;

/**
 * Registration screen styled after the Behance Login/Register UI showcase.
 */
public class RegisterActivity extends AppCompatActivity {

    private static final long SIMULATED_REGISTER_DELAY_MS = 800L;

    private final Handler mainHandler = new Handler(Looper.getMainLooper());
    @Nullable
    private Runnable pendingRegisterRunnable;

    private EditText firstNameView;
    private EditText lastNameView;
    private EditText emailView;
    private EditText passwordView;
    private View registerFormView;
    private View progressView;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        firstNameView = findViewById(R.id.fname);
        lastNameView = findViewById(R.id.lname);
        emailView = findViewById(R.id.email);
        passwordView = findViewById(R.id.password);
        registerFormView = findViewById(R.id.register_form);
        progressView = findViewById(R.id.register_progress);

        ImageButton passwordToggle = findViewById(R.id.password_toggle);
        PasswordToggleHelper.attach(passwordView, passwordToggle);

        passwordView.setOnEditorActionListener((textView, actionId, keyEvent) -> {
            if (actionId == EditorInfo.IME_ACTION_DONE || actionId == EditorInfo.IME_NULL) {
                attemptRegister();
                return true;
            }
            return false;
        });

        Button createAccountButton = findViewById(R.id.create_account_button);
        createAccountButton.setOnClickListener(view -> attemptRegister());
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (pendingRegisterRunnable != null) {
            mainHandler.removeCallbacks(pendingRegisterRunnable);
            pendingRegisterRunnable = null;
        }
    }

    private void attemptRegister() {
        if (pendingRegisterRunnable != null) {
            return;
        }

        firstNameView.setError(null);
        lastNameView.setError(null);
        emailView.setError(null);
        passwordView.setError(null);

        String firstName = firstNameView.getText().toString().trim();
        String lastName = lastNameView.getText().toString().trim();
        String email = emailView.getText().toString().trim();
        String password = passwordView.getText().toString();

        View focusView = null;

        if (TextUtils.isEmpty(password)) {
            passwordView.setError(getString(R.string.error_field_required));
            focusView = passwordView;
        } else if (!AuthValidator.isValidPassword(password)) {
            passwordView.setError(getString(R.string.error_invalid_password));
            focusView = passwordView;
        }

        if (TextUtils.isEmpty(email)) {
            emailView.setError(getString(R.string.error_field_required));
            focusView = emailView;
        } else if (!AuthValidator.isValidEmail(email)) {
            emailView.setError(getString(R.string.error_invalid_email));
            focusView = emailView;
        }

        if (!AuthValidator.isValidName(lastName)) {
            lastNameView.setError(getString(R.string.error_field_required));
            focusView = lastNameView;
        }

        if (!AuthValidator.isValidName(firstName)) {
            firstNameView.setError(getString(R.string.error_field_required));
            focusView = firstNameView;
        }

        if (focusView != null) {
            focusView.requestFocus();
            return;
        }

        showProgress(true);
        pendingRegisterRunnable = () -> {
            pendingRegisterRunnable = null;
            showProgress(false);

            String message = getString(R.string.message_register_success, firstName, lastName);
            Snackbar.make(registerFormView, message, Snackbar.LENGTH_LONG).show();
        };
        mainHandler.postDelayed(pendingRegisterRunnable, SIMULATED_REGISTER_DELAY_MS);
    }

    private void showProgress(boolean show) {
        int shortAnimTime = getResources().getInteger(android.R.integer.config_shortAnimTime);

        registerFormView.setVisibility(show ? View.GONE : View.VISIBLE);
        registerFormView.animate()
                .setDuration(shortAnimTime)
                .alpha(show ? 0f : 1f)
                .setListener(new AnimatorListenerAdapter() {
                    @Override
                    public void onAnimationEnd(Animator animation) {
                        registerFormView.setVisibility(show ? View.GONE : View.VISIBLE);
                    }
                });

        progressView.setVisibility(show ? View.VISIBLE : View.GONE);
        progressView.animate()
                .setDuration(shortAnimTime)
                .alpha(show ? 1f : 0f)
                .setListener(new AnimatorListenerAdapter() {
                    @Override
                    public void onAnimationEnd(Animator animation) {
                        progressView.setVisibility(show ? View.VISIBLE : View.GONE);
                    }
                });
    }
}
