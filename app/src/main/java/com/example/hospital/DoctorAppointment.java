package com.example.hospital;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import java.util.ArrayList;
import java.util.List;

import com.google.firebase.database.*;

public class DoctorAppointment extends AppCompatActivity {
    private RecyclerView recyclerView;
    public List<String> dataList;
    public String main;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_doctor_appointment);
        recyclerView = findViewById(R.id.recyclerView);
        dataList = new ArrayList<>();

        Button logout = findViewById(R.id.btnLogout);
        logout.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View view)
            {
                Intent intent = new Intent(DoctorAppointment.this, MainActivity.class);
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
                Intent intent = new Intent(DoctorAppointment.this, DoctorLogin.class);
                startActivity(intent);
                finish();
            }
        });

        String databaseUrl = "https://hospital-72a1c-default-rtdb.firebaseio.com/";
        String path = "user";
        DatabaseReference reference = FirebaseDatabase.getInstance(databaseUrl).getReference();
        reference.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot dataSnapshot) {
                if (dataSnapshot.exists()) {
                    for (DataSnapshot userSnapshot : dataSnapshot.child("user").getChildren()) {
                        String patientId = userSnapshot.child("PatientId").getValue(String.class);
                        if (userSnapshot.child("appointment").exists()) {
                            DataSnapshot appointmentSnapshot = userSnapshot.child("appointment");
                            String appointmentDate = appointmentSnapshot.child("date").getValue(String.class);
                            String feedback = appointmentSnapshot.child("feedback").getValue(String.class);
                            String rating = appointmentSnapshot.child("rating").getValue(String.class);
                            rating = rating.substring(0, rating.indexOf("."));

                            main = " patient Id : " + patientId + "\n Health rate : " + rating + "/5\n Feedback : " + feedback + "\n Appointment Date : " + appointmentDate;
                            dataList.add(main);
                        }
                    }

                    AppointmentAdapter adapter = new AppointmentAdapter(DoctorAppointment.this, dataList);
                    recyclerView.setLayoutManager(new LinearLayoutManager(DoctorAppointment.this));
                    recyclerView.setAdapter(adapter);
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
            }
        });
    }
}
