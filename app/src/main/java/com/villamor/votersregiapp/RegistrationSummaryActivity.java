package com.villamor.votersregiapp;

import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class RegistrationSummaryActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registration_summary);

        TextView tvName = findViewById(R.id.tvSummaryFullName);
        TextView tvDob = findViewById(R.id.tvSummaryDob);
        TextView tvAddress = findViewById(R.id.tvSummaryAddress);
        ImageView ivId = findViewById(R.id.ivSummaryId);
        Button btnConfirm = findViewById(R.id.btnFinalSubmit);
        Button btnBack = findViewById(R.id.btnBackToEdit);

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
            String imageUriString = extras.getString("imageUri", null);

            tvName.setText("Name: " + firstName + " " + middleName + " " + lastName);
            tvDob.setText("Date of Birth: " + dob);
            tvAddress.setText("Address: " + address + ", " + barangay + ", " + city + ", " + province);

            if (imageUriString != null) {
                ivId.setImageURI(Uri.parse(imageUriString));
            }
        }

        btnConfirm.setOnClickListener(v -> {
            Toast.makeText(this, "Registration Successfully Completed!", Toast.LENGTH_LONG).show();
            // In a real app, you'd send data to a server here
            setResult(RESULT_OK);
            finish();
        });

        btnBack.setOnClickListener(v -> finish());
    }
}