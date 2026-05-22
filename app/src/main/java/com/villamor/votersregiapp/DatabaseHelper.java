package com.villamor.votersregiapp;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "VotersApp.db";
    private static final int DATABASE_VERSION = 1;

    private static final String TABLE_USERS = "users";
    private static final String COLUMN_ID = "id";
    private static final String COLUMN_VOTER_ID = "voter_id";
    private static final String COLUMN_FULL_NAME = "full_name";
    private static final String COLUMN_EMAIL = "email";
    private static final String COLUMN_PHONE = "phone";
    private static final String COLUMN_PASSWORD = "password";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createTable = "CREATE TABLE " + TABLE_USERS + " (" +
                COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_VOTER_ID + " TEXT, " +
                COLUMN_FULL_NAME + " TEXT, " +
                COLUMN_EMAIL + " TEXT UNIQUE, " +
                COLUMN_PHONE + " TEXT, " +
                COLUMN_PASSWORD + " TEXT)";
        db.execSQL(createTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USERS);
        onCreate(db);
    }

    public String registerUser(String fullName, String email, String phone, String password) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        
        values.put(COLUMN_FULL_NAME, fullName);
        values.put(COLUMN_EMAIL, email);
        values.put(COLUMN_PHONE, phone);
        values.put(COLUMN_PASSWORD, password);
        values.put(COLUMN_VOTER_ID, ""); // Initialize empty

        long result = db.insert(TABLE_USERS, null, values);
        if (result == -1) {
            return null;
        } else {
            return "SUCCESS"; // Just return a success indicator
        }
    }

    public String assignVoterId(String email) {
        SQLiteDatabase db = this.getWritableDatabase();
        String voterId = generateVoterId();
        
        ContentValues values = new ContentValues();
        values.put(COLUMN_VOTER_ID, voterId);
        
        db.update(TABLE_USERS, values, COLUMN_EMAIL + " = ?", new String[]{email});
        return voterId;
    }

    public boolean checkUser(String email, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        String[] columns = {COLUMN_ID};
        String selection = COLUMN_EMAIL + " = ?" + " AND " + COLUMN_PASSWORD + " = ?";
        String[] selectionArgs = {email, password};
        
        Cursor cursor = db.query(TABLE_USERS, columns, selection, selectionArgs, null, null, null);
        int count = cursor.getCount();
        cursor.close();
        
        return count > 0;
    }

    public Cursor getAllUsers() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_USERS, null);
    }

    public Cursor getRegisteredVoters() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_USERS + " WHERE " + COLUMN_VOTER_ID + " != ''", null);
    }

    public Cursor getUserByVoterId(String voterId) {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_USERS + " WHERE " + COLUMN_VOTER_ID + " = ?", new String[]{voterId});
    }

    public boolean deleteUser(String email) {
        SQLiteDatabase db = this.getWritableDatabase();
        return db.delete(TABLE_USERS, COLUMN_EMAIL + " = ?", new String[]{email}) > 0;
    }

    public void deleteAllData() {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_USERS, null, null);
    }

    private String generateVoterId() {
        SQLiteDatabase db = this.getReadableDatabase();
        // Query to find the maximum numeric part of the Voter ID
        String query = "SELECT MAX(CAST(SUBSTR(" + COLUMN_VOTER_ID + ", 4) AS INTEGER)) FROM " + TABLE_USERS + 
                       " WHERE " + COLUMN_VOTER_ID + " LIKE 'PH-%'";
        Cursor cursor = db.rawQuery(query, null);
        
        int nextId = 11001;
        if (cursor != null && cursor.moveToFirst()) {
            int maxId = cursor.getInt(0);
            if (maxId > 0) {
                nextId = maxId + 1;
            }
            cursor.close();
        }
        return "PH-" + nextId;
    }
}
