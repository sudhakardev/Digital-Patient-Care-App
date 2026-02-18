package com.example.hospital;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;

import android.content.Intent;
import android.view.View;
import android.widget.Button;


public class PatientLogin extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_patient_login);

        Button logout = findViewById(R.id.btnLogout);
        logout.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View view)
            {
                Intent intent = new Intent(PatientLogin.this, MainActivity.class);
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
                Intent intent = new Intent(PatientLogin.this, MainActivity.class);
                startActivity(intent);
                finish();
            }
        });

        Button btnView = findViewById(R.id.btnView);
        Button btnAppoinment = findViewById(R.id.btnAppoinment);
        Button btnSetAlaram = findViewById(R.id.btnSetAlaram);
        Button btnViewAlaram = findViewById(R.id.btnViewAlaram);

        btnView.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View view)
            {
                Intent intent = new Intent(PatientLogin.this, PatientView.class);
                startActivity(intent);
                finish();
            }
        });

        btnAppoinment.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View view)
            {
                Intent intent = new Intent(PatientLogin.this, PatientAppointment.class);
                startActivity(intent);
                finish();
            }
        });

        btnSetAlaram.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View view)
            {
                Intent intent = new Intent(PatientLogin.this, Alarm.class);
                startActivity(intent);
                finish();
            }
        });

        btnViewAlaram.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View view)
            {
                Intent intent = new Intent(PatientLogin.this, ViewAlaram.class);
                startActivity(intent);
                finish();
            }
        });
    }
}