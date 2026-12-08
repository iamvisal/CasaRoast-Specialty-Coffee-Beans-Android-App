package com.casaroast.app;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.InputType;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;

public class RegisterActivity extends AppCompatActivity {

    private EditText etUsername;
    private EditText etEmail;
    private EditText etPassword;
    private ImageView btnTogglePassword;
    private TextView txtForgotPassword;
    private Button btnRegister;
    private View btnGoogle;
    private TextView txtLoginLink;

    private boolean isPasswordVisible = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
        setContentView(R.layout.activity_register);

        // Hide ActionBar
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        // System bar styling
        getWindow().setStatusBarColor(Color.TRANSPARENT);
        getWindow().setNavigationBarColor(Color.WHITE);
        WindowInsetsControllerCompat controller = new WindowInsetsControllerCompat(
                getWindow(), getWindow().getDecorView()
        );
        controller.setAppearanceLightStatusBars(true);
        controller.setAppearanceLightNavigationBars(true);

        // Views
        View root = findViewById(R.id.registerRoot);
        etUsername = findViewById(R.id.etUsername);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        btnTogglePassword = findViewById(R.id.btnTogglePassword);
        txtForgotPassword = findViewById(R.id.txtForgotPassword);
        btnRegister = findViewById(R.id.btnRegister);
        btnGoogle = findViewById(R.id.btnGoogle);
        txtLoginLink = findViewById(R.id.txtLoginLink);

        // Window Insets handling for responsiveness across all screens & keyboards
        if (root != null) {
            ViewCompat.setOnApplyWindowInsetsListener(root, (v, insets) -> {
                Insets systemBars = insets.getInsets(
                        WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout()
                );
                v.setPadding(
                        systemBars.left,
                        systemBars.top,
                        systemBars.right,
                        systemBars.bottom
                );
                return insets;
            });
        }

        // Toggle Password Visibility
        if (btnTogglePassword != null && etPassword != null) {
            btnTogglePassword.setOnClickListener(v -> {
                if (isPasswordVisible) {
                    etPassword.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
                    isPasswordVisible = false;
                } else {
                    etPassword.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD);
                    isPasswordVisible = true;
                }
                etPassword.setSelection(etPassword.getText().length());
            });
        }

        // Register Button Click
        if (btnRegister != null) {
            btnRegister.setOnClickListener(v -> handleRegister());
        }

        // Forgot Password Click
        if (txtForgotPassword != null) {
            txtForgotPassword.setOnClickListener(v ->
                    Toast.makeText(RegisterActivity.this, "Password reset link sent to email.", Toast.LENGTH_SHORT).show()
            );
        }

        // Google Sign In Click
        if (btnGoogle != null) {
            btnGoogle.setOnClickListener(v ->
                    Toast.makeText(RegisterActivity.this, "Connecting to Google Sign-In...", Toast.LENGTH_SHORT).show()
            );
        }

        // Navigate to Login Screen
        if (txtLoginLink != null) {
            txtLoginLink.setOnClickListener(v -> {
                Intent intent = new Intent(RegisterActivity.this, LoginActivity.class);
                startActivity(intent);
            });
        }
    }

    private void handleRegister() {
        String username = etUsername != null ? etUsername.getText().toString().trim() : "";
        String email = etEmail != null ? etEmail.getText().toString().trim() : "";
        String password = etPassword != null ? etPassword.getText().toString().trim() : "";

        if (TextUtils.isEmpty(username)) {
            username = "CoffeeLover";
            if (etUsername != null) etUsername.setText(username);
        }

        if (TextUtils.isEmpty(email)) {
            email = "customer@casaroast.com";
            if (etEmail != null) etEmail.setText(email);
        }

        if (TextUtils.isEmpty(password)) {
            password = "password";
            if (etPassword != null) etPassword.setText(password);
        }

        Toast.makeText(this, "Account created! Welcome to CasaRoast!", Toast.LENGTH_SHORT).show();

        Intent intent = new Intent(RegisterActivity.this, HomeActivity.class);
        startActivity(intent);
        finish();
    }
}