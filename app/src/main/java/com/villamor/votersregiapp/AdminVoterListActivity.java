package com.villamor.votersregiapp;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.ImageButton;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.materialswitch.MaterialSwitch;

import java.util.ArrayList;
import java.util.List;

public class AdminVoterListActivity extends AppCompatActivity {

    private RecyclerView rvVoterList;
    private DatabaseHelper dbHelper;
    private VoterAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_dashboard); // Reusing dash layout

        dbHelper = new DatabaseHelper(this);
        rvVoterList = findViewById(R.id.rvVoterList);
        ImageButton btnBack = findViewById(R.id.btnDashBack);
        MaterialSwitch swDelete = findViewById(R.id.swDeleteMode);
        
        swDelete.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (adapter != null) {
                adapter.setDeleteMode(isChecked);
            }
        });

        findViewById(R.id.btnSearchVoter).setOnClickListener(v -> showSearchDialog());
        findViewById(R.id.btnEditVoter).setOnClickListener(v -> android.widget.Toast.makeText(this, "Select a voter to edit", android.widget.Toast.LENGTH_SHORT).show());
        findViewById(R.id.btnDeleteVoter).setOnClickListener(v -> android.widget.Toast.makeText(this, "Select a voter to delete from the list", android.widget.Toast.LENGTH_SHORT).show());

        // Clear all button not needed here, or keep it? User asked for 2 screens.
        // Let's remove the clear button visibility for this screen if it exists.
        if (findViewById(R.id.btnClearAll) != null) {
            findViewById(R.id.btnClearAll).setVisibility(android.view.View.GONE);
        }

        btnBack.setOnClickListener(v -> finish());

        rvVoterList.setLayoutManager(new LinearLayoutManager(this));
        loadVoters();
    }

    private void loadVoters() {
        Cursor cursor = dbHelper.getRegisteredVoters();
        displayVotersFromCursor(cursor);
    }

    private void displayVotersFromCursor(Cursor cursor) {
        List<VoterAdapter.Voter> voters = new ArrayList<>();
        if (cursor != null && cursor.moveToFirst()) {
            do {
                String voterId = cursor.getString(1);
                String name = cursor.getString(2);
                String email = cursor.getString(3);
                voters.add(new VoterAdapter.Voter(name, email, voterId));
            } while (cursor.moveToNext());
            cursor.close();
        }
        adapter = new VoterAdapter(voters, voter -> {
            new AlertDialog.Builder(this)
                    .setTitle("Delete Voter")
                    .setMessage("Are you sure you want to delete " + voter.name + "?")
                    .setPositiveButton("Yes", (dialog, which) -> {
                        if (dbHelper.deleteUser(voter.email)) {
                            android.widget.Toast.makeText(this, "Voter deleted", android.widget.Toast.LENGTH_SHORT).show();
                            loadVoters();
                        }
                    })
                    .setNegativeButton("No", null)
                    .show();
        });
        rvVoterList.setAdapter(adapter);
    }

    private void showSearchDialog() {
        android.widget.EditText etSearch = new android.widget.EditText(this);
        etSearch.setHint("Enter Voter ID (e.g. PH-11001)");
        etSearch.setPadding(50, 40, 50, 40);

        new androidx.appcompat.app.AlertDialog.Builder(this)
                .setTitle("Search Voter")
                .setView(etSearch)
                .setPositiveButton("Search", (dialog, which) -> {
                    String query = etSearch.getText().toString().trim();
                    if (!query.isEmpty()) {
                        Cursor cursor = dbHelper.getUserByVoterId(query);
                        if (cursor != null && cursor.getCount() > 0) {
                            displayVotersFromCursor(cursor);
                        } else {
                            android.widget.Toast.makeText(this, "Voter not found", android.widget.Toast.LENGTH_SHORT).show();
                        }
                    } else {
                        loadVoters();
                    }
                })
                .setNegativeButton("Show All", (dialog, which) -> loadVoters())
                .show();
    }
}
