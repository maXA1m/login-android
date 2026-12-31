package com.maxa1m.loginpage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.snackbar.Snackbar;

/**
 * Login screen styled after the Behance Login/Register UI showcase.
 */
public class LoginActivity extends AppCompatActivity {

    private static final long SIMULATED_AUTH_DELAY_MS = 800L;

    private final Handler mainHandler = new Handler(Looper.getMainLooper());
    @Nullable
    private Runnable pendingAuthRunnable;

    private EditText emailView;
    private EditText passwordView;
    private View progressView;
    private View loginFormView;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        emailView = findViewById(R.id.email);
        passwordView = findViewById(R.id.password);
        loginFormView = findViewById(R.id.login_form);
        progressView = findViewById(R.id.login_progress);

        ImageButton passwordToggle = findViewById(R.id.password_toggle);
        PasswordToggleHelper.attach(passwordView, passwordToggle);

        passwordView.setOnEditorActionListener((textView, actionId, keyEvent) -> {
            if (actionId == EditorInfo.IME_ACTION_DONE || actionId == EditorInfo.IME_NULL) {
                attemptLogin();
                return true;
            }
            return false;
        });

        Button signInButton = findViewById(R.id.email_sign_in_button);
        signInButton.setOnClickListener(view -> attemptLogin());

        FloatingActionButton registerFab = findViewById(R.id.add);
        registerFab.setOnClickListener(view ->
                startActivity(new Intent(LoginActivity.this, RegisterActivity.class)));

        TextView forgotPasswordView = findViewById(R.id.forgot_password);
        forgotPasswordView.setOnClickListener(view ->
                Snackbar.make(loginFormView, R.string.message_forgot_password, Snackbar.LENGTH_SHORT)
                        .show());

        TextView termsView = findViewById(R.id.terms);
        termsView.setOnClickListener(view ->
                Snackbar.make(loginFormView, R.string.message_terms_notice, Snackbar.LENGTH_SHORT)
                        .show());
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        cancelPendingAuth();
    }

    private void attemptLogin() {
        if (pendingAuthRunnable != null) {
            return;
        }

        emailView.setError(null);
        passwordView.setError(null);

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

        if (focusView != null) {
            focusView.requestFocus();
            return;
        }

        showProgress(true);
        pendingAuthRunnable = () -> {
            pendingAuthRunnable = null;
            showProgress(false);

            AuthValidator.AuthResult result = AuthValidator.authenticate(email, password);
            if (result == AuthValidator.AuthResult.WRONG_PASSWORD) {
                passwordView.setError(getString(R.string.error_incorrect_password));
                passwordView.requestFocus();
            } else {
                String message = getString(R.string.message_login_success, email);
                Snackbar.make(loginFormView, message, Snackbar.LENGTH_LONG).show();
            }
        };
        mainHandler.postDelayed(pendingAuthRunnable, SIMULATED_AUTH_DELAY_MS);
    }

    private void cancelPendingAuth() {
        if (pendingAuthRunnable != null) {
            mainHandler.removeCallbacks(pendingAuthRunnable);
            pendingAuthRunnable = null;
        }
    }

    private void showProgress(boolean show) {
        int shortAnimTime = getResources().getInteger(android.R.integer.config_shortAnimTime);

        loginFormView.setVisibility(show ? View.GONE : View.VISIBLE);
        loginFormView.animate()
                .setDuration(shortAnimTime)
                .alpha(show ? 0f : 1f)
                .setListener(new AnimatorListenerAdapter() {
                    @Override
                    public void onAnimationEnd(Animator animation) {
                        loginFormView.setVisibility(show ? View.GONE : View.VISIBLE);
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
