package com.example.tailormate;

import android.app.Activity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class EditCustomerActivity extends Activity {

    private DatabaseHandler db;
    private Customer customer;

    private EditText etName;
    private EditText etPhone;
    private EditText etAddress;
    private EditText etNotes;

    private Button btnSave;
    private Button btnCancel;

    private long customerId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_customer);

        db = new DatabaseHandler(this);

        etName = findViewById(R.id.etEditName);
        etPhone = findViewById(R.id.etEditPhone);
        etAddress = findViewById(R.id.etEditAddress);
        etNotes = findViewById(R.id.etEditNotes);

        btnSave = findViewById(R.id.btnSaveCustomer);
        btnCancel = findViewById(R.id.btnCancelEdit);

        customerId = getIntent().getLongExtra("customer_id", -1);

        if (customerId == -1) {
            Toast.makeText(this,
                    "Customer ID is missing",
                    Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        loadCustomer();

        btnSave.setOnClickListener(v -> saveChanges());
        btnCancel.setOnClickListener(v -> finish());
    }

    private void loadCustomer() {

        customer = db.getCustomer(customerId);

        if (customer == null) {
            Toast.makeText(this,
                    "Customer not found",
                    Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        etName.setText(customer.getName());
        etPhone.setText(customer.getPhone());
        etAddress.setText(customer.getAddress());
        etNotes.setText(customer.getNotes());
    }

    private void saveChanges() {

        String name = etName.getText().toString().trim();
        String phone = etPhone.getText().toString().trim();
        String address = etAddress.getText().toString().trim();
        String notes = etNotes.getText().toString().trim();

        if (name.isEmpty()) {
            etName.setError("Name is required");
            etName.requestFocus();
            return;
        }

        if (phone.isEmpty()) {
            etPhone.setError("Phone is required");
            etPhone.requestFocus();
            return;
        }

        customer.setName(name);
        customer.setPhone(phone);
        customer.setAddress(address);
        customer.setNotes(notes);

        int result = db.updateCustomer(customer);

        if (result > 0) {
            Toast.makeText(this,
                    "Customer updated successfully",
                    Toast.LENGTH_SHORT).show();
            finish();
        } else {
            Toast.makeText(this,
                    "Update failed",
                    Toast.LENGTH_SHORT).show();
        }
    }
}
