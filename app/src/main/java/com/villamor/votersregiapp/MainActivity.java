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

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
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

        Button btnDialogLogin = dialogView.findViewById(R.id.btnDialogLogin);
        AlertDialog dialog = builder.create();

        btnDialogLogin.setOnClickListener(v -> {
            // Logic for login can be added here
            Toast.makeText(MainActivity.this, "Login successful!", Toast.LENGTH_SHORT).show();
            dialog.dismiss();
            
            // Navigate to Voter Registration Screen
            Intent intent = new Intent(MainActivity.this, VoterRegistrationActivity.class);
            startActivity(intent);
        });

        dialog.show();
    }

    private void showRegisterDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        LayoutInflater inflater = getLayoutInflater();
        View dialogView = inflater.inflate(R.layout.dialog_register, null);
        builder.setView(dialogView);

        Button btnDialogRegister = dialogView.findViewById(R.id.btnDialogRegister);
        AlertDialog dialog = builder.create();

        btnDialogRegister.setOnClickListener(v -> {
            // Logic for registration can be added here
            Toast.makeText(MainActivity.this, "Registration successful!", Toast.LENGTH_SHORT).show();
            dialog.dismiss();
        });

        dialog.show();
    }
}