package com.example.siakad;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    private EditText etNpm, etPassword;
    private Button btnLogin;
    private ImageView ivTogglePassword, ivLogo;
    private TextView tvForgotPassword, tvRegister, tvAppName;
    private boolean isPasswordVisible = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        // Inisialisasi views
        initViews();

        // Setup listeners
        setupListeners();
    }

    private void initViews() {
        ivLogo = findViewById(R.id.iv_logo);
        tvAppName = findViewById(R.id.tv_app_name);
        etNpm = findViewById(R.id.et_npm);
        etPassword = findViewById(R.id.et_password);
        ivTogglePassword = findViewById(R.id.iv_toggle_password);
        btnLogin = findViewById(R.id.btn_login);
        tvForgotPassword = findViewById(R.id.tv_forgot_password);
        tvRegister = findViewById(R.id.tv_register);
    }

    private void setupListeners() {
        // Toggle visibility password
        ivTogglePassword.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                togglePasswordVisibility();
            }
        });

        // Tombol login
        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                attemptLogin();
            }
        });

        // Lupa password
        tvForgotPassword.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Intent ke halaman lupa password
                Toast.makeText(LoginActivity.this, "Fitur Lupa Password", Toast.LENGTH_SHORT).show();
            }
        });

        // Daftar akun baru
        tvRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Intent ke halaman registrasi
                Toast.makeText(LoginActivity.this, "Fitur Daftar Akun Baru", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void togglePasswordVisibility() {
        if (isPasswordVisible) {
            // Hide password
            etPassword.setTransformationMethod(PasswordTransformationMethod.getInstance());
            ivTogglePassword.setImageResource(R.drawable.ic_eye_off);
            isPasswordVisible = false;
        } else {
            // Show password
            etPassword.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
            ivTogglePassword.setImageResource(R.drawable.ic_eye_on);
            isPasswordVisible = true;
        }
        // Move cursor to end
        etPassword.setSelection(etPassword.getText().length());
    }

    private void attemptLogin() {
        // Reset errors
        etNpm.setError(null);
        etPassword.setError(null);

        // Get input values
        String npm = etNpm.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        boolean isValid = true;
        View focusView = null;

        // Validasi NPM
        if (TextUtils.isEmpty(npm)) {
            etNpm.setError("NPM tidak boleh kosong");
            focusView = etNpm;
            isValid = false;
        } else if (npm.length() < 8) {
            etNpm.setError("NPM minimal 8 digit");
            focusView = etNpm;
            isValid = false;
        }

        // Validasi Password
        if (TextUtils.isEmpty(password)) {
            etPassword.setError("Password tidak boleh kosong");
            if (focusView == null) {
                focusView = etPassword;
            }
            isValid = false;
        } else if (password.length() < 6) {
            etPassword.setError("Password minimal 6 karakter");
            if (focusView == null) {
                focusView = etPassword;
            }
            isValid = false;
        }

        if (!isValid) {
            focusView.requestFocus();
            return;
        }

        // Proses login (contoh sederhana)
        performLogin(npm, password);
    }

    private void performLogin(String npm, String password) {
        // TODO: Implement actual login logic dengan API
        // Contoh validasi sederhana

        if (npm.equals("23020302") && password.equals("nitaaayu")) {
            Toast.makeText(this, "Login Berhasil!", Toast.LENGTH_SHORT).show();

            // Pindah ke MainActivity
            Intent intent = new Intent(LoginActivity.this, DashboardActivity.class);
            intent.putExtra("npm", npm);
            startActivity(intent);
            finish();
        } else {
            Toast.makeText(this, "NPM atau Password salah!", Toast.LENGTH_SHORT).show();
        }
    }
}

