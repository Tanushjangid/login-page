package com.example.loginpage;

import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText etUsername, etPassword;
    private Button btnSignIn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Views
        View blurBackground = findViewById(R.id.blurBackground);
        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        btnSignIn = findViewById(R.id.btnSignIn);

        // Apply REAL blur to background only (Android 12+)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S && blurBackground != null) {
            RenderEffect blurEffect = RenderEffect.createBlurEffect(
                    18f, 18f, Shader.TileMode.CLAMP);
            blurBackground.setRenderEffect(blurEffect);
        }

        // Login button logic
        btnSignIn.setOnClickListener(v -> {

            String username = etUsername.getText().toString().trim();
            String password = etPassword.getText().toString().trim();

            if (username.isEmpty() || password.isEmpty()) {
                Toast.makeText(
                        MainActivity.this,
                        "Please enter username and password",
                        Toast.LENGTH_SHORT
                ).show();
                return;
            }

            if (username.equals("Tanush") && password.equals("1234")) {
                Toast.makeText(
                        MainActivity.this,
                        "Login successful",
                        Toast.LENGTH_SHORT
                ).show();
            } else {
                Toast.makeText(
                        MainActivity.this,
                        "Login failed",
                        Toast.LENGTH_SHORT
                ).show();
            }
        });
    }
}
