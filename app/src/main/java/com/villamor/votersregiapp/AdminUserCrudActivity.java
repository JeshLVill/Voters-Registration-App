package com.villamor.votersregiapp;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class AdminUserCrudActivity extends AppCompatActivity {

    private RecyclerView rvUserList;
    private DatabaseHelper dbHelper;
    private UserCrudAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_user_crud);

        dbHelper = new DatabaseHelper(this);
        rvUserList = findViewById(R.id.rvUserList);
        ImageButton btnBack = findViewById(R.id.btnCrudBack);
        
        findViewById(R.id.btnSearchUser).setOnClickListener(v -> showSearchDialog());
        findViewById(R.id.btnEditUser).setOnClickListener(v -> Toast.makeText(this, "Select a user to edit", Toast.LENGTH_SHORT).show());
        findViewById(R.id.btnDeleteUserAction).setOnClickListener(v -> Toast.makeText(this, "Select a user to delete from the list", Toast.LENGTH_SHORT).show());

        btnBack.setOnClickListener(v -> finish());

        rvUserList.setLayoutManager(new LinearLayoutManager(this));
        loadUsers();
    }

    private void loadUsers() {
        List<VoterAdapter.Voter> users = new ArrayList<>();
        Cursor cursor = dbHelper.getAllUsers();
        displayUsersFromCursor(cursor);
    }

    private void displayUsersFromCursor(Cursor cursor) {
        List<VoterAdapter.Voter> users = new ArrayList<>();
        if (cursor != null && cursor.moveToFirst()) {
            do {
                String voterId = cursor.getString(1);
                String name = cursor.getString(2);
                String email = cursor.getString(3);
                users.add(new VoterAdapter.Voter(name, email, voterId));
            } while (cursor.moveToNext());
            cursor.close();
        }

        adapter = new UserCrudAdapter(users, email -> {
            new AlertDialog.Builder(this)
                    .setTitle("Delete User")
                    .setMessage("Are you sure you want to delete this account?")
                    .setPositiveButton("Delete", (dialog, which) -> {
                        if (dbHelper.deleteUser(email)) {
                            Toast.makeText(this, "User deleted", Toast.LENGTH_SHORT).show();
                            loadUsers();
                        }
                    })
                    .setNegativeButton("Cancel", null)
                    .show();
        });
        rvUserList.setAdapter(adapter);
    }

    private void showSearchDialog() {
        android.widget.EditText etSearch = new android.widget.EditText(this);
        etSearch.setHint("Enter Voter ID (e.g. PH-11001)");
        etSearch.setPadding(50, 40, 50, 40);

        new AlertDialog.Builder(this)
                .setTitle("Search by Voter ID")
                .setView(etSearch)
                .setPositiveButton("Search", (dialog, which) -> {
                    String query = etSearch.getText().toString().trim();
                    if (!query.isEmpty()) {
                        Cursor cursor = dbHelper.getUserByVoterId(query);
                        if (cursor != null && cursor.getCount() > 0) {
                            displayUsersFromCursor(cursor);
                        } else {
                            Toast.makeText(this, "No user found with that Voter ID", Toast.LENGTH_SHORT).show();
                        }
                    } else {
                        loadUsers(); // Reset if empty
                    }
                })
                .setNegativeButton("Show All", (dialog, which) -> loadUsers())
                .show();
    }
}
