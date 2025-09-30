package com.example.posapp.features.auth;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.posapp.MainActivity;
import com.example.posapp.R;
import com.example.posapp.features.dashboard.DashboardActivity;

public class LoginActivity extends AppCompatActivity {

    EditText edtUsername, edtPassword;
    Button btnLogin;
    ProgressBar progressBar;
    TextView tvForgotPassword, tvSignUp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        edtUsername = findViewById(R.id.edtUsername);
        edtPassword = findViewById(R.id.edtPassword);
        btnLogin = findViewById(R.id.btnLogin);
        progressBar = findViewById(R.id.progressBar);
        tvForgotPassword = findViewById(R.id.tvForgotPassword);
        tvSignUp = findViewById(R.id.tvSignUp);

        btnLogin.setOnClickListener(v -> {
            String username = edtUsername.getText().toString().trim();
            String password = edtPassword.getText().toString().trim();

            if (username.isEmpty() || password.isEmpty()) {
                Toast.makeText(LoginActivity.this, "Isi semua field!", Toast.LENGTH_SHORT).show();
                return;
            }

            progressBar.setVisibility(View.VISIBLE);
            btnLogin.setEnabled(false);

            // Simulate login process
            new android.os.Handler().postDelayed(() -> {
                if (username.equals("admin") && password.equals("1234")) {
                    Toast.makeText(LoginActivity.this, "Login berhasil!", Toast.LENGTH_SHORT).show();
                    startActivity(new Intent(LoginActivity.this, MainActivity.class));
                    finish();
                } else {
                    Toast.makeText(LoginActivity.this, "Username / Password salah", Toast.LENGTH_SHORT).show();
                }

                progressBar.setVisibility(View.GONE);
                btnLogin.setEnabled(true);
            }, 1500);
        });

        // Handle Forgot Password click
        tvForgotPassword.setOnClickListener(v -> {
            Toast.makeText(LoginActivity.this, "Fitur lupa password akan segera hadir!", Toast.LENGTH_SHORT).show();
        });

        // Handle Sign Up click
        tvSignUp.setOnClickListener(v -> {
            Toast.makeText(LoginActivity.this, "Fitur registrasi akan segera hadir!", Toast.LENGTH_SHORT).show();
        });
    }
}
