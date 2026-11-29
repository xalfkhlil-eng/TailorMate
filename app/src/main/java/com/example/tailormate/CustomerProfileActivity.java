package com.example.tailormate;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

public class CustomerProfileActivity extends Activity {

    private DatabaseHandler db;
    private Customer customer;

    private TextView tvName;
    private TextView tvPhone;
    private TextView tvAddress;
    private TextView tvNotes;

    private Button btnEdit;
    private Button btnBack;

    private long customerId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_customer_profile);

        db = new DatabaseHandler(this);

        tvName = findViewById(R.id.tvProfileName);
        tvPhone = findViewById(R.id.tvProfilePhone);
        tvAddress = findViewById(R.id.tvProfileAddress);
        tvNotes = findViewById(R.id.tvProfileNotes);

        btnEdit = findViewById(R.id.btnEditCustomer);
        btnBack = findViewById(R.id.btnBack);

        customerId = getIntent().getLongExtra("customer_id", -1);

        if (customerId == -1) {
            Toast.makeText(this,
                    "Customer ID is missing",
                    Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        btnEdit.setOnClickListener(v -> {
            Intent intent = new Intent(
                    CustomerProfileActivity.this,
                    EditCustomerActivity.class
            );

            intent.putExtra("customer_id", customerId);
            startActivity(intent);
        });

        btnBack.setOnClickListener(v -> finish());
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadCustomer();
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

        tvName.setText(customer.getName());
        tvPhone.setText(customer.getPhone());

        tvAddress.setText(
                customer.getAddress() == null ||
                customer.getAddress().isEmpty()
                        ? "No address"
                        : customer.getAddress()
        );

        tvNotes.setText(
                customer.getNotes() == null ||
                customer.getNotes().isEmpty()
                        ? "No notes"
                        : customer.getNotes()
        );
    }
}
