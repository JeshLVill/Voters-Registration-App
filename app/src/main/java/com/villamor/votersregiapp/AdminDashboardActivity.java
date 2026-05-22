package com.villamor.votersregiapp;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class AdminDashboardActivity extends AppCompatActivity {

    private RecyclerView rvVoterList;
    private VoterAdapter adapter;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_dashboard);

        dbHelper = new DatabaseHelper(this);
        rvVoterList = findViewById(R.id.rvVoterList);
        ImageButton btnBack = findViewById(R.id.btnDashBack);
        Button btnClearAll = findViewById(R.id.btnClearAll);

        btnBack.setOnClickListener(v -> finish());
        btnClearAll.setOnClickListener(v -> showClearAllConfirmation());

        rvVoterList.setLayoutManager(new LinearLayoutManager(this));
        loadVoterData();
    }

    private void showClearAllConfirmation() {
        new AlertDialog.Builder(this)
                .setTitle("Clear All Data")
                .setMessage("Are you sure you want to delete all registered voters? This action cannot be undone.")
                .setPositiveButton("Delete All", (dialog, which) -> {
                    dbHelper.deleteAllData();
                    loadVoterData(); // Refresh list
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void loadVoterData() {
        List<VoterAdapter.Voter> voters = new ArrayList<>();
        Cursor cursor = dbHelper.getAllUsers();

        if (cursor != null && cursor.moveToFirst()) {
            do {
                // Indices might change if schema changes, but based on DatabaseHelper:
                // 1: voter_id, 2: full_name, 3: email
                String voterId = cursor.getString(1);
                String name = cursor.getString(2);
                String email = cursor.getString(3);
                voters.add(new VoterAdapter.Voter(name, email, voterId));
            } while (cursor.moveToNext());
            cursor.close();
        }

        adapter = new VoterAdapter(voters);
        rvVoterList.setAdapter(adapter);
    }
}
