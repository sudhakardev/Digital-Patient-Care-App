package com.example.hospital;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class PatientView extends AppCompatActivity {
    private void alert(String msg) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Success")
                .setMessage(msg)
                .setPositiveButton("OK", null)
                .show();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_patient_view);

        Button logout = findViewById(R.id.btnLogout);
        logout.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View view)
            {
                Intent intent = new Intent(PatientView.this, MainActivity.class);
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
                Intent intent = new Intent(PatientView.this, PatientLogin.class);
                startActivity(intent);
                finish();
            }
        });

        TextView textViewPatientId = findViewById(R.id.textViewPatientId);
        TextView textViewPatientName = findViewById(R.id.textViewPatientName);
        TextView textViewPatientHealth = findViewById(R.id.textViewPatientHealth);
        TextView textViewDate = findViewById(R.id.textViewDate);

        //from data holder
        String patientId = PatientDataHolder.getInstance().getPatientId();

        String databaseUrl = "https://hospital-72a1c-default-rtdb.firebaseio.com/";
        String path = "user";
        DatabaseReference reference = FirebaseDatabase.getInstance(databaseUrl).getReference(path).child(patientId);
        reference.addValueEventListener(new ValueEventListener()
        {
            @Override
            public void onDataChange(@NonNull DataSnapshot dataSnapshot) {
                if (dataSnapshot.exists()) {
                    String patientId = dataSnapshot.child("PatientId").getValue(String.class);
                    String Date = dataSnapshot.child("Date").getValue(String.class);
                    String PatientName = dataSnapshot.child("PatientName").getValue(String.class);
                    String PatientHealth = dataSnapshot.child("PatientHealth").getValue(String.class);
                    textViewPatientId.setText("Patient ID: " + patientId);
                    textViewPatientName.setText("Patient Name: " + PatientName);
                    textViewPatientHealth.setText("Patient Health: " +PatientHealth );
                    textViewDate.setText("Recommended Medicine: " +Date );
                }

            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });







    }
}