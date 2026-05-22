package com.villamor.votersregiapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageButton;

import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.card.MaterialCardView;

public class AdminMenuActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_menu);

        ImageButton btnBack = findViewById(R.id.btnMenuBack);
        MaterialCardView cardUsers = findViewById(R.id.cardUserMgmt);
        MaterialCardView cardVoters = findViewById(R.id.cardVoterMgmt);

        btnBack.setOnClickListener(v -> finish());

        cardUsers.setOnClickListener(v -> {
            Intent intent = new Intent(this, AdminUserCrudActivity.class);
            startActivity(intent);
        });

        cardVoters.setOnClickListener(v -> {
            Intent intent = new Intent(this, AdminVoterListActivity.class);
            startActivity(intent);
        });
    }
}
