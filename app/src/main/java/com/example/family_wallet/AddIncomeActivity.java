package com.example.family_wallet;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.DatePicker;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

public class AddIncomeActivity extends AppCompatActivity {

    // UI Components
    private ImageView backButton;
    private TextView titleText;
    private TextInputEditText amountInput, descriptionInput, dateInput;
    private Spinner incomeSourceSpinner, paymentMethodSpinner;
    private MaterialButton saveButton;

    // Data
    private Calendar selectedDate;
    private final SimpleDateFormat dateFormat = new SimpleDateFormat("dd MMM yyyy", Locale.getDefault());

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_income);

        initializeViews();
        setupClickListeners();
        setupSpinners();
        setupCurrentDate();
    }

    private void initializeViews() {
        backButton = findViewById(R.id.back_button);
        titleText = findViewById(R.id.title_text);
        amountInput = findViewById(R.id.amount_input);
        descriptionInput = findViewById(R.id.description_input);
        dateInput = findViewById(R.id.date_input);
        incomeSourceSpinner = findViewById(R.id.income_source_spinner);
        paymentMethodSpinner = findViewById(R.id.payment_method_spinner);
        saveButton = findViewById(R.id.save_button);

        titleText.setText("Add Income");
    }

    private void setupClickListeners() {
        // Back button
        backButton.setOnClickListener(v -> finish());

        // Date picker
        dateInput.setOnClickListener(v -> showDatePickerDialog());
        dateInput.setOnFocusChangeListener((v, hasFocus) -> {
            if (hasFocus) showDatePickerDialog();
        });

        // Save button
        saveButton.setOnClickListener(v -> saveIncome());
    }

    private void setupSpinners() {
        // Income Sources
        List<String> incomeSources = new ArrayList<>();
        incomeSources.add("Salary");
        incomeSources.add("Freelance");
        incomeSources.add("Business");
        incomeSources.add("Investment");
        incomeSources.add("Rental Income");
        incomeSources.add("Bonus");
        incomeSources.add("Gift");
        incomeSources.add("Other");

        ArrayAdapter<String> incomeAdapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                incomeSources
        );
        incomeAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        incomeSourceSpinner.setAdapter(incomeAdapter);

        // Payment Methods
        List<String> paymentMethods = new ArrayList<>();
        paymentMethods.add("Cash");
        paymentMethods.add("Bank Transfer");
        paymentMethods.add("UPI");
        paymentMethods.add("Credit Card");
        paymentMethods.add("Debit Card");
        paymentMethods.add("Cheque");
        paymentMethods.add("Other");

        ArrayAdapter<String> paymentAdapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                paymentMethods
        );
        paymentAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        paymentMethodSpinner.setAdapter(paymentAdapter);

        // Set default selections
        incomeSourceSpinner.setSelection(0); // Salary
        paymentMethodSpinner.setSelection(1); // Bank Transfer
    }

    private void setupCurrentDate() {
        selectedDate = Calendar.getInstance();
        dateInput.setText(dateFormat.format(selectedDate.getTime()));
    }

    private void showDatePickerDialog() {
        DatePickerDialog datePickerDialog = new DatePickerDialog(
                this,
                (view, year, month, dayOfMonth) -> {
                    selectedDate.set(year, month, dayOfMonth);
                    dateInput.setText(dateFormat.format(selectedDate.getTime()));
                },
                selectedDate.get(Calendar.YEAR),
                selectedDate.get(Calendar.MONTH),
                selectedDate.get(Calendar.DAY_OF_MONTH)
        );

        // Set max date to today (can't add income for future dates)
        datePickerDialog.getDatePicker().setMaxDate(System.currentTimeMillis());
        datePickerDialog.show();
    }

    private void saveIncome() {
        // Get input values
        String amountStr = amountInput.getText().toString().trim();
        String description = descriptionInput.getText().toString().trim();
        String date = dateInput.getText().toString().trim();
        String incomeSource = incomeSourceSpinner.getSelectedItem().toString();
        String paymentMethod = paymentMethodSpinner.getSelectedItem().toString();

        // Validation
        if (amountStr.isEmpty()) {
            Toast.makeText(this, "Please enter amount", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double amount = Double.parseDouble(amountStr);
            if (amount <= 0) {
                Toast.makeText(this, "Amount must be greater than 0", Toast.LENGTH_SHORT).show();
                return;
            }

            if (description.isEmpty()) {
                description = incomeSource + " Income";
            }

            // Format amount with currency symbol
            String formattedAmount = String.format(Locale.getDefault(), "₹ %,.0f", amount);

            // Create Income object (you can save to database here)
            Income income = new Income(
                    description,
                    formattedAmount,
                    date,
                    incomeSource,
                    paymentMethod
            );

            // Save to database or shared preferences
            saveIncomeToStorage(income);

            // Show success message
            Toast.makeText(this, "Income added successfully!", Toast.LENGTH_SHORT).show();

            // Navigate back or clear form
            clearForm();

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter a valid amount", Toast.LENGTH_SHORT).show();
        }
    }

    private void saveIncomeToStorage(Income income) {
        // TODO: Implement your database logic here
        // For now, just show a toast
        String message = String.format(
                "Income saved:\n%s\nAmount: %s\nDate: %s\nSource: %s\nMethod: %s",
                income.getDescription(),
                income.getAmount(),
                income.getDate(),
                income.getSource(),
                income.getPaymentMethod()
        );

        // You can save to SharedPreferences, Room Database, or Firebase
        // Example with SharedPreferences:
        /*
        SharedPreferences prefs = getSharedPreferences("income_data", MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();
        editor.putString("last_income", message);
        editor.apply();
        */
    }

    private void clearForm() {
        amountInput.setText("");
        descriptionInput.setText("");
        // Keep date as current date
        setupCurrentDate();
        incomeSourceSpinner.setSelection(0);
        paymentMethodSpinner.setSelection(1);
        amountInput.requestFocus();
    }

    // Income model class
    public static class Income {
        private String description;
        private String amount;
        private String date;
        private String source;
        private String paymentMethod;

        public Income(String description, String amount, String date, String source, String paymentMethod) {
            this.description = description;
            this.amount = amount;
            this.date = date;
            this.source = source;
            this.paymentMethod = paymentMethod;
        }

        public String getDescription() { return description; }
        public String getAmount() { return amount; }
        public String getDate() { return date; }
        public String getSource() { return source; }
        public String getPaymentMethod() { return paymentMethod; }
    }
}