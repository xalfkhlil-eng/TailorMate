package com.example.tailormate;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class SettingsActivity extends AppCompatActivity {

    private EditText etShopName, etLicenseId;
    private Spinner spUnitSystem, spCurrency;
    private Button btnSaveSettings;

    private DatabaseHandler db;

    private final String[] units = {"cm", "inch"};
    private final String[] currencies = {"USD", "IQD", "EUR"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        db = new DatabaseHandler(this);

        etShopName = findViewById(R.id.etShopName);
        etLicenseId = findViewById(R.id.etLicenseId);
        spUnitSystem = findViewById(R.id.spUnitSystem);
        spCurrency = findViewById(R.id.spCurrency);
        btnSaveSettings = findViewById(R.id.btnSaveSettings);

        setupSpinners();
        loadSettings();

        btnSaveSettings.setOnClickListener(v -> saveSettings());

        // Bottom Navigation
        findViewById(R.id.navHome).setOnClickListener(v ->
                openTab(DashboardActivity.class));

        findViewById(R.id.navCustomers).setOnClickListener(v ->
                openTab(CustomersActivity.class));

        findViewById(R.id.navMeasurements).setOnClickListener(v ->
                openTab(MeasurementHistoryActivity.class));

        // Already on Settings screen
        findViewById(R.id.navSettings).setOnClickListener(v -> { });
    }

    private void openTab(Class<?> destination) {
        Intent intent = new Intent(this, destination);
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP |
                Intent.FLAG_ACTIVITY_SINGLE_TOP);
        startActivity(intent);
        finish();
    }

    private void setupSpinners() {

        ArrayAdapter<String> unitAdapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                units
        );

        unitAdapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spUnitSystem.setAdapter(unitAdapter);

        ArrayAdapter<String> currencyAdapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                currencies
        );

        currencyAdapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spCurrency.setAdapter(currencyAdapter);
    }

    private void loadSettings() {

        etShopName.setText(
                db.getSetting("shop_name", "My Atelier")
        );

        etLicenseId.setText(
                db.getSetting("license_id", "")
        );

        selectSpinnerValue(
                spUnitSystem,
                units,
                db.getSetting("unit_system", "cm")
        );

        selectSpinnerValue(
                spCurrency,
                currencies,
                db.getSetting("currency", "USD")
        );
    }

    private void selectSpinnerValue(
            Spinner spinner,
            String[] values,
            String selectedValue
    ) {

        for (int i = 0; i < values.length; i++) {
            if (values[i].equalsIgnoreCase(selectedValue)) {
                spinner.setSelection(i);
                return;
            }
        }

        spinner.setSelection(0);
    }

    private void saveSettings() {

        String shopName = etShopName.getText()
                .toString().trim();

        String licenseId = etLicenseId.getText()
                .toString().trim();

        if (shopName.isEmpty()) {
            etShopName.setError("Shop name is required");
            etShopName.requestFocus();
            return;
        }

        String unit = spUnitSystem.getSelectedItem().toString();
        String currency = spCurrency.getSelectedItem().toString();

        db.setSetting("shop_name", shopName);
        db.setSetting("license_id", licenseId);
        db.setSetting("unit_system", unit);
        db.setSetting("currency", currency);

        Toast.makeText(
                this,
                "Settings saved successfully",
                Toast.LENGTH_SHORT
        ).show();

        finish();
    }
}