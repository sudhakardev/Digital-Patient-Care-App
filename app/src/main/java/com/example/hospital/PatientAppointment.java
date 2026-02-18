package com.example.hospital;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.RatingBar;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;



import java.util.Calendar;
import java.util.Map;

public class PatientAppointment extends AppCompatActivity {
    private void alert(String msg) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Success")
                .setMessage(msg)
                .setPositiveButton("OK", null)
                .show();
    }

    private EditText editTextDatePicker;
    private RatingBar ratingBar;
    private EditText editTextFeedback;
    private DatePicker datePicker;
    private Calendar calendar;
    private Button btnSubmit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_patient_appointment);

        Button logout = findViewById(R.id.btnLogout);
        logout.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View view)
            {
                Intent intent = new Intent(PatientAppointment.this, MainActivity.class);
                startActivity(intent);
                finish();
            }
        });

        Button back = findViewById(R.id.btnBack);
        back.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View view)
            {
                Intent intent = new Intent(PatientAppointment.this, PatientLogin.class);
                startActivity(intent);
                finish();
            }
        });

        ratingBar = findViewById(R.id.ratingBar);
        editTextFeedback = findViewById(R.id.editTextFeedback);
        editTextDatePicker = findViewById(R.id.editTextDatePicker);
        datePicker = findViewById(R.id.datePicker);
        calendar = Calendar.getInstance();
        btnSubmit=findViewById(R.id.btnSubmit);

        btnSubmit.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                String rating = String.valueOf(ratingBar.getRating());
                String feedback = editTextFeedback.getText().toString();
                String selectedDate = editTextDatePicker.getText().toString();

                String patientId = PatientDataHolder.getInstance().getPatientId();

                DatabaseReference databaseReference = FirebaseDatabase.getInstance().getReference("user").child(patientId);
                Appointment appointment=new Appointment(selectedDate,feedback,rating);
                Map<String, Object> appointmentValues = appointment.toMap();
                databaseReference.child(String.valueOf("appointment")).setValue(appointmentValues);
            }
        });


        editTextDatePicker.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                showDatePickerDialog();
            }
        });

    }

    private void showDatePickerDialog()
    {
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int dayOfMonth = calendar.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePickerDialog = new DatePickerDialog(this,
                new DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(DatePicker view, int year, int monthOfYear, int dayOfMonth)
                    {
                        calendar.set(Calendar.YEAR, year);
                        calendar.set(Calendar.MONTH, monthOfYear);
                        calendar.set(Calendar.DAY_OF_MONTH, dayOfMonth);
                        updateEditTextDate();
                    }
                }, year, month, dayOfMonth);
        datePickerDialog.show();
    }
    private void updateEditTextDate()
    {
        String selectedDate = formatDate(calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH), calendar.get(Calendar.DAY_OF_MONTH));
        editTextDatePicker.setText(selectedDate);
    }
    private String formatDate(int year, int month, int day)
    {
        return String.format("%04d-%02d-%02d", year, month + 1, day);
    }
}