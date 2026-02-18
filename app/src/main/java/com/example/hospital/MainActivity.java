package com.example.hospital;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.Objects;

public class MainActivity extends AppCompatActivity
{

    private void alert(String msg) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Success")
                .setMessage(msg)
                .setPositiveButton("OK", null)
                .show();
    }
    private void showSuccessDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Success")
                .setMessage("Login successful!")
                .setPositiveButton("OK", null)
                .show();
    }

    private void showErrorDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Error")
                .setMessage("Incorrect username or password. Please try again.")
                .setPositiveButton("OK", null)
                .show();
    }

    private void openAnotherPage(Context context) {
        Intent intent = new Intent(context, DoctorLogin.class);
        startActivity(intent);
        finish();
    }


    private void loginWithFirebase(String patientId,String PatientName) {
        String databaseUrl = "https://hospital-72a1c-default-rtdb.firebaseio.com/";
        String path = "user";
        DatabaseReference reference = FirebaseDatabase.getInstance(databaseUrl).getReference(path).child(patientId);
        reference.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot dataSnapshot)
            {
                if (dataSnapshot.exists())
                {
                    String patientId = dataSnapshot.child("PatientId").getValue(String.class);
                    String patientName = dataSnapshot.child("PatientName").getValue(String.class);
                    String date = dataSnapshot.child("Date").getValue(String.class);
                    String patientHealth = dataSnapshot.child("PatientHealth").getValue(String.class);
                    User user = new User(patientId, patientName, patientHealth, date);

                    //data holder
                    PatientDataHolder.getInstance().setPatientId(patientId);

                    if (Objects.equals(user.getPatientName(), PatientName))
                    {
                        Intent intent = new Intent(MainActivity.this, PatientLogin.class);
                        startActivity(intent);
                        finish();
                    }
                }
                else
                {
                    alert("Patient not found");
                }


            }

            @Override
            public void onCancelled(@NonNull DatabaseError error)
            {

            }
        });
    }


    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnSubmit = findViewById(R.id.btnSubmit);
        EditText editTextUsername = findViewById(R.id.editTextUsername);
        EditText editTextPassword = findViewById(R.id.editTextPassword);

        btnSubmit.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View view)
            {
                String username = editTextUsername.getText().toString();
                String password = editTextPassword.getText().toString();

                if(username.equals("admin"))
                {
                    if(password.equals("admin"))
                    {
                        showSuccessDialog();
                        openAnotherPage(MainActivity.this);
                    }
                    else
                    {
                        showErrorDialog();
                    }
                }
                else
                {
                   loginWithFirebase(username,password);
                }
            }
        });

    }
}