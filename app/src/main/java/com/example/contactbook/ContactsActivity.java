package com.example.contactbook;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.SimpleAdapter;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.HashMap;

public class ContactsActivity extends AppCompatActivity {

    ListView listViewContacts;
    EditText etSearch;

    DatabaseHelper databaseHelper;

    ArrayList<HashMap<String, String>> contactList;
    SimpleAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contacts);

        listViewContacts = findViewById(R.id.listViewContacts);
        etSearch = findViewById(R.id.etSearch);

        databaseHelper = new DatabaseHelper(this);

        loadContacts("");

        etSearch.addTextChangedListener(
                new android.text.TextWatcher() {

                    @Override
                    public void beforeTextChanged(
                            CharSequence s, int start,
                            int count, int after) {
                    }

                    @Override
                    public void onTextChanged(
                            CharSequence s, int start,
                            int before, int count) {

                        loadContacts(s.toString());
                    }

                    @Override
                    public void afterTextChanged(
                            android.text.Editable s) {
                    }
                }
        );

        listViewContacts.setOnItemClickListener(
                (parent, view, position, id) -> {

                    HashMap<String, String> selected =
                            contactList.get(position);

                    int contactId =
                            Integer.parseInt(selected.get("id"));

                    Intent intent = new Intent(
                            ContactsActivity.this,
                            EditContactActivity.class
                    );

                    intent.putExtra("id", contactId);

                    startActivity(intent);
                }
        );
    }

    private void loadContacts(String keyword) {

        Cursor cursor;

        if (keyword.isEmpty()) {
            cursor = databaseHelper.getAllContacts();
        } else {
            cursor = databaseHelper.searchContacts(keyword);
        }

        contactList = new ArrayList<>();

        while (cursor.moveToNext()) {

            HashMap<String, String> contact =
                    new HashMap<>();

            contact.put(
                    "id",
                    cursor.getString(
                            cursor.getColumnIndexOrThrow("id")
                    )
            );

            contact.put(
                    "name",
                    cursor.getString(
                            cursor.getColumnIndexOrThrow("name")
                    )
            );

            contact.put(
                    "phone",
                    cursor.getString(
                            cursor.getColumnIndexOrThrow("phone")
                    )
            );

            contactList.add(contact);
        }

        cursor.close();

        adapter = new SimpleAdapter(
                this,
                contactList,
                android.R.layout.simple_list_item_2,
                new String[]{"name", "phone"},
                new int[]{
                        android.R.id.text1,
                        android.R.id.text2
                }
        );

        listViewContacts.setAdapter(adapter);
    }

    @Override
    protected void onResume() {
        super.onResume();

        if (databaseHelper != null) {
            loadContacts(etSearch.getText().toString());
        }
    }
}