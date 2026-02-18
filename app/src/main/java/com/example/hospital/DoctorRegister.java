package com.example.hospital;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;

import com.example.hospital.User;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.Calendar;
import java.util.Map;



public class DoctorRegister extends AppCompatActivity {

    private Button btnSubmit;
    private EditText editTextPatientId, editTextPatientName, editTextPatientHealth, editTextRecommendedMedicine;

    private void showSuccessDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Success")
                .setMessage("Register successful!")
                .setPositiveButton("OK", null)
                .show();
    }


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_doctor_register);

        Button logout = findViewById(R.id.btnLogout);
        logout.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View view)
            {
                Intent intent = new Intent(DoctorRegister.this, MainActivity.class);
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
                Intent intent = new Intent(DoctorRegister.this, DoctorLogin.class);
                startActivity(intent);
                finish();
            }
        });

        btnSubmit = findViewById(R.id.btnSubmit);
        editTextPatientId = findViewById(R.id.editTextPatientId);
        editTextPatientName = findViewById(R.id.editTextPatientName);
        editTextPatientHealth = findViewById(R.id.editTextHealthDetails);
        editTextRecommendedMedicine = findViewById(R.id.editTextRecommendedMedicine);



        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view)
            {
                String PatientId = editTextPatientId.getText().toString();
                String PatientName = editTextPatientName.getText().toString();
                String PatientHealth = editTextPatientHealth.getText().toString();
                String Date = editTextRecommendedMedicine.getText().toString();

                DatabaseReference databaseReference = FirebaseDatabase.getInstance().getReference("user1");
                User newUser = new User(PatientId, PatientName, PatientHealth, Date);
                Map<String, Object> userValues = newUser.toMap();
                databaseReference.child(String.valueOf(newUser.getPatientId())).setValue(userValues);
                showSuccessDialog();

                editTextPatientId.getText().clear();
                editTextPatientName.getText().clear();
                editTextPatientHealth.getText().clear();
                editTextRecommendedMedicine.getText().clear();

                //test
                DatabaseReference Reference = FirebaseDatabase.getInstance().getReference("user");
                Reference.removeValue().addOnSuccessListener(new OnSuccessListener<Void>() {
                    @Override
                    public void onSuccess(Void unused) {}});
                //test
            }
        });
    }

}
