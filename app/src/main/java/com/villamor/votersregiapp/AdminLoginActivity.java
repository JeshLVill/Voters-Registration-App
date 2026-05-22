package com.villamor.votersregiapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class AdminLoginActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_login);

        ImageButton btnBack = findViewById(R.id.btnAdminBack);
        EditText etUsername = findViewById(R.id.etAdminUsername);
        EditText etPassword = findViewById(R.id.etAdminPassword);
        Button btnLogin = findViewById(R.id.btnAdminLoginSubmit);

        btnBack.setOnClickListener(v -> finish());

        btnLogin.setOnClickListener(v -> {
            // Restriction removed as requested - allowing direct access for now
            Toast.makeText(this, "Admin Access Granted", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(this, AdminDashboardActivity.class);
            startActivity(intent);
            finish();
        });
    }
}
