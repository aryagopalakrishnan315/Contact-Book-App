package com.example.contactbook;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class AddContactActivity extends AppCompatActivity {

    EditText etName, etPhone, etEmail, etAddress;
    Button btnSaveContact, btnBackHome;

    DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_contact);

        etName = findViewById(R.id.etName);
        etPhone = findViewById(R.id.etPhone);
        etEmail = findViewById(R.id.etEmail);
        etAddress = findViewById(R.id.etAddress);

        btnSaveContact = findViewById(R.id.btnSaveContact);
        btnBackHome = findViewById(R.id.btnBackHome);

        databaseHelper = new DatabaseHelper(this);

        // Save Contact
        btnSaveContact.setOnClickListener(v -> {

            String name = etName.getText().toString().trim();
            String phone = etPhone.getText().toString().trim();
            String email = etEmail.getText().toString().trim();
            String address = etAddress.getText().toString().trim();

            if (name.isEmpty() || phone.isEmpty()) {

                Toast.makeText(this,
                        "Please enter Name and Phone Number",
                        Toast.LENGTH_SHORT).show();

            } else {

                boolean inserted = databaseHelper.insertContact(
                        name,
                        phone,
                        email,
                        address
                );

                if (inserted) {

                    Toast.makeText(this,
                            "Contact saved successfully",
                            Toast.LENGTH_SHORT).show();

                    finish();

                } else {

                    Toast.makeText(this,
                            "Failed to save contact",
                            Toast.LENGTH_SHORT).show();
                }
            }
        });

        // Back to Home
        btnBackHome.setOnClickListener(v -> {
            finish();
        });
    }
}