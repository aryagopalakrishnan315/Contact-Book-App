package com.example.contactbook;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class EditContactActivity extends AppCompatActivity {

    EditText etName, etPhone, etEmail, etAddress;

    Button btnUpdate, btnDelete;

    DatabaseHelper databaseHelper;

    int contactId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_edit_contact);

        etName = findViewById(R.id.etEditName);
        etPhone = findViewById(R.id.etEditPhone);
        etEmail = findViewById(R.id.etEditEmail);
        etAddress = findViewById(R.id.etEditAddress);

        btnUpdate = findViewById(R.id.btnUpdate);
        btnDelete = findViewById(R.id.btnDelete);

        databaseHelper = new DatabaseHelper(this);

        contactId = getIntent().getIntExtra("id", -1);

        loadContact();

        btnUpdate.setOnClickListener(v -> updateContact());

        btnDelete.setOnClickListener(v -> deleteContact());
    }

    private void loadContact() {

        Cursor cursor = databaseHelper.getContact(contactId);

        if (cursor.moveToFirst()) {

            etName.setText(
                    cursor.getString(
                            cursor.getColumnIndexOrThrow("name")
                    )
            );

            etPhone.setText(
                    cursor.getString(
                            cursor.getColumnIndexOrThrow("phone")
                    )
            );

            etEmail.setText(
                    cursor.getString(
                            cursor.getColumnIndexOrThrow("email")
                    )
            );

            etAddress.setText(
                    cursor.getString(
                            cursor.getColumnIndexOrThrow("address")
                    )
            );
        }

        cursor.close();
    }

    private void updateContact() {

        String name = etName.getText().toString().trim();
        String phone = etPhone.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String address = etAddress.getText().toString().trim();

        if (name.isEmpty() || phone.isEmpty()) {

            Toast.makeText(
                    this,
                    "Name and phone are required",
                    Toast.LENGTH_SHORT
            ).show();

            return;
        }

        boolean updated = databaseHelper.updateContact(
                contactId,
                name,
                phone,
                email,
                address
        );

        if (updated) {

            Toast.makeText(
                    this,
                    "Contact updated successfully",
                    Toast.LENGTH_SHORT
            ).show();

            finish();

        } else {

            Toast.makeText(
                    this,
                    "Update failed",
                    Toast.LENGTH_SHORT
            ).show();
        }
    }

    private void deleteContact() {

        boolean deleted =
                databaseHelper.deleteContact(contactId);

        if (deleted) {

            Toast.makeText(
                    this,
                    "Contact deleted",
                    Toast.LENGTH_SHORT
            ).show();

            finish();

        } else {

            Toast.makeText(
                    this,
                    "Delete failed",
                    Toast.LENGTH_SHORT
            ).show();
        }
    }
}