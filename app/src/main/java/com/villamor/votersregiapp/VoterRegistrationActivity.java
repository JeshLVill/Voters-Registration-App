package com.villamor.votersregiapp;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.OnBackPressedCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class VoterRegistrationActivity extends AppCompatActivity {

    private ImageView ivIdPreview;
    private Uri selectedImageUri;
    private ActivityResultLauncher<String> mGetContent;

    private EditText etFirstName, etMiddleName, etLastName, etDob;
    private EditText etAddress, etBarangay, etCity, etProvince;
    private String userEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_voter_registration);

        userEmail = getIntent().getStringExtra("userEmail");

        // Initialize Views
        etFirstName = findViewById(R.id.etFirstName);
        etMiddleName = findViewById(R.id.etMiddleName);
        etLastName = findViewById(R.id.etLastName);
        etDob = findViewById(R.id.etDob);
        etAddress = findViewById(R.id.etAddress);
        etBarangay = findViewById(R.id.etBarangay);
        etCity = findViewById(R.id.etCity);
        etProvince = findViewById(R.id.etProvince);
        
        ivIdPreview = findViewById(R.id.ivIdPreview);
        Button btnUploadId = findViewById(R.id.btnUploadId);
        Button btnSubmit = findViewById(R.id.btnSubmitReg);
        ImageButton btnBack = findViewById(R.id.btnBack);

        btnBack.setOnClickListener(v -> showBackConfirmationDialog());

        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                showBackConfirmationDialog();
            }
        });

        // Initialize Image Picker
        mGetContent = registerForActivityResult(new ActivityResultContracts.GetContent(),
                uri -> {
                    if (uri != null) {
                        selectedImageUri = uri;
                        ivIdPreview.setImageURI(uri);
                        ivIdPreview.setBackground(null);
                    }
                });

        btnUploadId.setOnClickListener(v -> mGetContent.launch("image/*"));

        btnSubmit.setOnClickListener(v -> {
            // Collect data
            Intent intent = new Intent(this, RegistrationSummaryActivity.class);
            intent.putExtra("firstName", etFirstName.getText().toString());
            intent.putExtra("middleName", etMiddleName.getText().toString());
            intent.putExtra("lastName", etLastName.getText().toString());
            intent.putExtra("dob", etDob.getText().toString());
            intent.putExtra("address", etAddress.getText().toString());
            intent.putExtra("barangay", etBarangay.getText().toString());
            intent.putExtra("city", etCity.getText().toString());
            intent.putExtra("province", etProvince.getText().toString());
            intent.putExtra("userEmail", userEmail);
            
            if (selectedImageUri != null) {
                intent.putExtra("imageUri", selectedImageUri.toString());
            }
            
            startActivityForResult(intent, 100);
        });
    }

    private void showBackConfirmationDialog() {
        new AlertDialog.Builder(this)
                .setTitle("Exit Registration")
                .setMessage("Are you sure you want to go back? Your progress will be lost.")
                .setPositiveButton("Yes, Exit", (dialog, which) -> finish())
                .setNegativeButton("Stay", null)
                .show();
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 100 && resultCode == RESULT_OK) {
            finish(); // Close this screen if summary was confirmed
        }
    }
}