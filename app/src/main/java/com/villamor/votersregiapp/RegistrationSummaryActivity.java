package com.villamor.votersregiapp;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class RegistrationSummaryActivity extends AppCompatActivity {

    private DatabaseHelper dbHelper;
    private String userEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registration_summary);

        dbHelper = new DatabaseHelper(this);
        TextView tvName = findViewById(R.id.tvSummaryFullName);
        TextView tvDob = findViewById(R.id.tvSummaryDob);
        TextView tvAddress = findViewById(R.id.tvSummaryAddress);
        ImageView ivId = findViewById(R.id.ivSummaryId);
        Button btnConfirm = findViewById(R.id.btnFinalSubmit);
        Button btnBack = findViewById(R.id.btnBackToEdit);
        ImageButton btnBackToMain = findViewById(R.id.btnBackToMain);

        btnBackToMain.setOnClickListener(v -> showBackToMainConfirmationDialog());

        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                // If they use system back, maybe they just want to edit? 
                // The prompt asked for "back button ... that directs to activity main".
                // I'll show the "Back to Main" dialog for the header button.
                // For system back, usually it goes to previous screen (Edit).
                // But let's follow the prompt strictly for the new button.
                finish(); // Standard back behavior: go to edit
            }
        });

        // Get data from intent
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            String firstName = extras.getString("firstName", "");
            String middleName = extras.getString("middleName", "");
            String lastName = extras.getString("lastName", "");
            String dob = extras.getString("dob", "");
            String address = extras.getString("address", "");
            String barangay = extras.getString("barangay", "");
            String city = extras.getString("city", "");
            String province = extras.getString("province", "");
            userEmail = extras.getString("userEmail", "");
            String imageUriString = extras.getString("imageUri", null);

            tvName.setText("Name: " + firstName + " " + middleName + " " + lastName);
            tvDob.setText("Date of Birth: " + dob);
            tvAddress.setText("Address: " + address + ", " + barangay + ", " + city + ", " + province);

            if (imageUriString != null) {
                ivId.setImageURI(Uri.parse(imageUriString));
            }
        }

        btnConfirm.setOnClickListener(v -> {
            String voterId = dbHelper.assignVoterId(userEmail);
            
            new AlertDialog.Builder(this)
                    .setTitle("Registration Successful!")
                    .setMessage("You have successfully registered as an official voter.\n\nYour Voter ID is: " + voterId)
                    .setPositiveButton("Finish", (dialog, which) -> {
                        setResult(RESULT_OK);
                        finish();
                    })
                    .setCancelable(false)
                    .show();
        });

        btnBack.setOnClickListener(v -> finish());
    }

    private void showBackToMainConfirmationDialog() {
        new AlertDialog.Builder(this)
                .setTitle("Exit to Home")
                .setMessage("Are you sure you want to return to the main menu? All registration data will be lost.")
                .setPositiveButton("Yes, Exit", (dialog, which) -> {
                    Intent intent = new Intent(this, MainActivity.class);
                    intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                    startActivity(intent);
                    finish();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }
}