package com.villamor.votersregiapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.textfield.TextInputEditText;

public class MainActivity extends AppCompatActivity {

    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        
        dbHelper = new DatabaseHelper(this);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Button btnLogin = findViewById(R.id.btnLogin);
        Button btnRegister = findViewById(R.id.btnRegister);
        Button btnAdminLogin = findViewById(R.id.btnAdminLogin);

        btnLogin.setOnClickListener(v -> showLoginDialog());
        btnRegister.setOnClickListener(v -> showRegisterDialog());
        btnAdminLogin.setOnClickListener(v -> {
            Toast.makeText(this, "Admin access is restricted", Toast.LENGTH_SHORT).show();
        });
    }

    private void showLoginDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        LayoutInflater inflater = getLayoutInflater();
        View dialogView = inflater.inflate(R.layout.dialog_login, null);
        builder.setView(dialogView);

        TextInputEditText etEmail = dialogView.findViewById(R.id.etLoginEmail);
        TextInputEditText etPassword = dialogView.findViewById(R.id.etLoginPassword);
        Button btnDialogLogin = dialogView.findViewById(R.id.btnDialogLogin);
        AlertDialog dialog = builder.create();

        btnDialogLogin.setOnClickListener(v -> {
            String email = etEmail.getText().toString().trim();
            String password = etPassword.getText().toString().trim();

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            if (dbHelper.checkUser(email, password)) {
                Toast.makeText(MainActivity.this, "Login successful!", Toast.LENGTH_SHORT).show();
                dialog.dismiss();
                
                // Navigate to Voter Registration Screen
                Intent intent = new Intent(MainActivity.this, VoterRegistrationActivity.class);
                startActivity(intent);
            } else {
                Toast.makeText(this, "Invalid email or password", Toast.LENGTH_SHORT).show();
            }
        });

        dialog.show();
    }

    private void showRegisterDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        LayoutInflater inflater = getLayoutInflater();
        View dialogView = inflater.inflate(R.layout.dialog_register, null);
        builder.setView(dialogView);

        TextInputEditText etFullName = dialogView.findViewById(R.id.etRegFullName);
        TextInputEditText etEmail = dialogView.findViewById(R.id.etRegEmail);
        TextInputEditText etPhone = dialogView.findViewById(R.id.etRegPhone);
        TextInputEditText etPassword = dialogView.findViewById(R.id.etRegPassword);
        Button btnDialogRegister = dialogView.findViewById(R.id.btnDialogRegister);
        
        AlertDialog dialog = builder.create();

        btnDialogRegister.setOnClickListener(v -> {
            String name = etFullName.getText().toString().trim();
            String email = etEmail.getText().toString().trim();
            String phone = etPhone.getText().toString().trim();
            String password = etPassword.getText().toString().trim();

            if (name.isEmpty() || email.isEmpty() || phone.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            String voterId = dbHelper.registerUser(name, email, phone, password);
            if (voterId != null) {
                new AlertDialog.Builder(this)
                        .setTitle("Registration Successful")
                        .setMessage("Your account has been created.\n\nYour Voter ID is: " + voterId)
                        .setPositiveButton("Login Now", (d, which) -> {
                            dialog.dismiss();
                            showLoginDialog();
                        })
                        .show();
            } else {
                Toast.makeText(MainActivity.this, "Registration failed. Email might already be registered.", Toast.LENGTH_SHORT).show();
            }
        });

        dialog.show();
    }
}