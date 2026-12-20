package com.example.project;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class LoginActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_login);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        EditText etEmail = findViewById(R.id.etEmail);
        EditText etPass = findViewById(R.id.etPass);
        Button btnLogin = findViewById(R.id.btnLogin);
        TextView tvGoRegister = findViewById(R.id.tvGoRegister);
        Button btnQuickSkip = findViewById(R.id.btnQuickSkip);

        // Data from the register screen (null if we came from Splash)
        String regUsername = getIntent().getStringExtra("username");
        String regEmail = getIntent().getStringExtra("email");
        String regPass = getIntent().getStringExtra("password");

        // Auto-prefill default fields
        if (etEmail != null) {
            etEmail.setText(regEmail != null ? regEmail : "email");
        }
        if (etPass != null) {
            etPass.setText(regPass != null ? regPass : "password");
        }

        // Temporary quick button to navigate directly to MainActivity
        if (btnQuickSkip != null) {
            btnQuickSkip.setOnClickListener(v -> {
                Intent intent = new Intent(this, MainActivity.class);
                intent.putExtra("username", regUsername != null ? regUsername : "username");
                startActivity(intent);
                finish();
            });
        }

        btnLogin.setOnClickListener(v -> {
            String email = etEmail.getText().toString().trim();
            String pass = etPass.getText().toString().trim();

            if (email.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
            } else if (regEmail == null || regPass == null) {
                // Allow login with prefilled values as fallback
                Intent intent = new Intent(this, MainActivity.class);
                intent.putExtra("username", "username");
                startActivity(intent);
                finish();
            } else if (email.equals(regEmail) && pass.equals(regPass)) {
                Toast.makeText(this, "Login successful!", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(this, MainActivity.class);
                intent.putExtra("username", regUsername != null ? regUsername : "username");
                startActivity(intent);
                finish();
            } else {
                Toast.makeText(this, "Wrong e-mail or password", Toast.LENGTH_SHORT).show();
            }
        });

        tvGoRegister.setOnClickListener(v -> {
            Intent intent = new Intent(this, RegisterActivity.class);
            startActivity(intent);
            finish();
        });
    }
}