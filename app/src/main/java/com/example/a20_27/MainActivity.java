package com.example.a20_27;


import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    EditText editName, editMobile, editAddress;
    Spinner spinnerIssue;
    Button btnRegister;
    TextView textResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editName = findViewById(R.id.editName);
        editMobile = findViewById(R.id.editMobile);
        editAddress = findViewById(R.id.editAddress);
        spinnerIssue = findViewById(R.id.spinnerIssue);
        btnRegister = findViewById(R.id.btnRegister);
        textResult = findViewById(R.id.textResult);

        String[] issues = {
                "Electricity Issue",
                "Water Supply Issue",
                "Gas Leakage",
                "Internet Problem",
                "Billing Issue",
                "Other"
        };

        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, issues);
        spinnerIssue.setAdapter(adapter);

        btnRegister.setOnClickListener(v -> registerComplaint());
    }

    private void registerComplaint() {
        String name = editName.getText().toString().trim();
        String mobile = editMobile.getText().toString().trim();
        String address = editAddress.getText().toString().trim();
        String issue = spinnerIssue.getSelectedItem().toString();

        if (name.isEmpty() || mobile.isEmpty() || address.isEmpty()) {
            textResult.setText("Please fill all details.");
            return;
        }

        // Generate 6-digit Complaint ID
        int complaintId = new Random().nextInt(900000) + 100000;

        String summary =
                "Complaint Registered!\n\n" +
                        "Name: " + name + "\n" +
                        "Mobile: " + mobile + "\n" +
                        "Issue: " + issue + "\n" +
                        "Complaint ID: " + complaintId + "\n" +
                        "We will reach you shortly.";

        textResult.setText(summary);
    }
}
