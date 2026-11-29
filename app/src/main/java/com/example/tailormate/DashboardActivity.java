package com.example.tailormate;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class DashboardActivity extends AppCompatActivity {

    private DatabaseHandler db;
    private TextView tvShopName, tvCustomerCount;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        db = new DatabaseHandler(this);

        tvShopName = findViewById(R.id.tvShopName);
        tvCustomerCount = findViewById(R.id.tvCustomerCount);

        // View all customers
        findViewById(R.id.tvViewAll).setOnClickListener(v ->
                openCustomers());

        // New Customer
        Button btnNewCustomer = findViewById(R.id.btnNewCustomer);
        btnNewCustomer.setOnClickListener(v -> {
            Intent intent = new Intent(this, CustomersActivity.class);
            intent.putExtra("OPEN_ADD", true);
            startActivity(intent);
        });

        // New Measurement
        findViewById(R.id.btnNewMeasure).setOnClickListener(v ->
                startActivity(new Intent(this,
                        GarmentSelectionActivity.class)));

        // History
        findViewById(R.id.btnHistory).setOnClickListener(v ->
                openMeasurements());

        // Bottom Navigation
        findViewById(R.id.navHome).setOnClickListener(v -> {
            // Already on Home
        });

        findViewById(R.id.navCustomers).setOnClickListener(v ->
                openCustomers());

        findViewById(R.id.navMeasurements).setOnClickListener(v ->
                openMeasurements());

        findViewById(R.id.navSettings).setOnClickListener(v ->
                startActivity(new Intent(this,
                        SettingsActivity.class)));
    }

    private void openCustomers() {
        startActivity(new Intent(this, CustomersActivity.class));
    }

    private void openMeasurements() {
        startActivity(new Intent(this,
                MeasurementHistoryActivity.class));
    }

    @Override
    protected void onResume() {
        super.onResume();

        tvShopName.setText(
                db.getSetting("shop_name", "My Atelier"));

        tvCustomerCount.setText(
                String.valueOf(db.getCustomerCount()));
    }
}