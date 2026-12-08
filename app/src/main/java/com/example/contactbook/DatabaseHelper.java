package com.example.contactbook;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "ContactBook.db";
    private static final int DATABASE_VERSION = 1;

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        String query = "CREATE TABLE contacts (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "name TEXT, " +
                "phone TEXT, " +
                "email TEXT, " +
                "address TEXT)";

        db.execSQL(query);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS contacts");
        onCreate(db);
    }

    public boolean insertContact(String name, String phone,
                                 String email, String address) {

        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();

        values.put("name", name);
        values.put("phone", phone);
        values.put("email", email);
        values.put("address", address);

        long result = db.insert("contacts", null, values);

        return result != -1;
    }

    public Cursor getAllContacts() {

        SQLiteDatabase db = this.getReadableDatabase();

        return db.rawQuery(
                "SELECT * FROM contacts ORDER BY name ASC",
                null
        );
    }

    public Cursor searchContacts(String keyword) {

        SQLiteDatabase db = this.getReadableDatabase();

        return db.rawQuery(
                "SELECT * FROM contacts WHERE name LIKE ? OR phone LIKE ?",
                new String[]{"%" + keyword + "%", "%" + keyword + "%"}
        );
    }

    public Cursor getContact(int id) {

        SQLiteDatabase db = this.getReadableDatabase();

        return db.rawQuery(
                "SELECT * FROM contacts WHERE id = ?",
                new String[]{String.valueOf(id)}
        );
    }

    public boolean updateContact(int id, String name,
                                 String phone, String email,
                                 String address) {

        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();

        values.put("name", name);
        values.put("phone", phone);
        values.put("email", email);
        values.put("address", address);

        int result = db.update(
                "contacts",
                values,
                "id=?",
                new String[]{String.valueOf(id)}
        );

        return result > 0;
    }

    public boolean deleteContact(int id) {

        SQLiteDatabase db = this.getWritableDatabase();

        int result = db.delete(
                "contacts",
                "id=?",
                new String[]{String.valueOf(id)}
        );

        return result > 0;
    }
}