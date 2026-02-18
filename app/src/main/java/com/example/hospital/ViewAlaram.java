package com.example.hospital;

import static java.lang.System.in;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.Toast;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.List;

public class ViewAlaram extends AppCompatActivity {
    private RecyclerView recyclerView;
    public List<String> dataList;
    public String main;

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
        setContentView(R.layout.activity_view_alaram);

        recyclerView = findViewById(R.id.recyclerView);
        dataList = new ArrayList<>();
        Spinner spinner = findViewById(R.id.spinner);

        Button btnDelete = findViewById(R.id.btnSomeAction);
        btnDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                String selectedItem = (String) spinner.getSelectedItem();

                String patientId = PatientDataHolder.getInstance().getPatientId();
                String databaseUrl = "https://hospital-72a1c-default-rtdb.firebaseio.com/";
                String path = "user";
                DatabaseReference reference = FirebaseDatabase.getInstance(databaseUrl).getReference(path).child(patientId).child("Alarms");

                reference.addValueEventListener(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot dataSnapshot) {
                        for (DataSnapshot childSnapshot : dataSnapshot.getChildren())
                        {
                            String childValue = String.valueOf(childSnapshot.getValue());
                            if (childValue.contains(selectedItem))
                            {
                                DatabaseReference reference1 = FirebaseDatabase.getInstance(databaseUrl).getReference(path).child(patientId).child("Alarms").child(childSnapshot.getKey());
                                reference1.removeValue().addOnSuccessListener(new OnSuccessListener<Void>()
                                {
                                    @Override
                                    public void onSuccess(Void aVoid)
                                    {
                                        PatientDataHolder.getInstance().setMainTime("0");
                                        Toast.makeText(ViewAlaram.this, "Alarm deleted successful!", Toast.LENGTH_SHORT).show();
                                    }
                                }).addOnFailureListener(new OnFailureListener() {
                                    @Override
                                    public void onFailure(@NonNull Exception e)
                                    {

                                    }
                                });
                            }

                        }
                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {
                        // Handle onCancelled
                    }
                });

            }
        });


        Button logout = findViewById(R.id.btnLogout);
        logout.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View view)
            {
                Intent intent = new Intent(ViewAlaram.this, MainActivity.class);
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
                Intent intent = new Intent(ViewAlaram.this, PatientLogin.class);
                startActivity(intent);
                finish();
            }
        });

        String patientId = PatientDataHolder.getInstance().getPatientId();
        String databaseUrl = "https://hospital-72a1c-default-rtdb.firebaseio.com/";
        String path = "user";
        DatabaseReference reference = FirebaseDatabase.getInstance(databaseUrl).getReference(path).child(patientId);


        reference.addValueEventListener(new ValueEventListener()
        {
            @Override
            public void onDataChange(@NonNull  DataSnapshot dataSnapshot)
            {
                for (DataSnapshot AlarmsSnapshot : dataSnapshot.child("Alarms").getChildren())
                {
                    main=AlarmsSnapshot.child("Alarm").getValue(String.class);
                    dataList.add(main);
                }


                ArrayAdapter<String> adapter1 = new ArrayAdapter<>(ViewAlaram.this, android.R.layout.simple_spinner_item, dataList);
                adapter1.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                spinner.setAdapter(adapter1);


                AlarmAdapter adapter = new AlarmAdapter(ViewAlaram.this, dataList);
                recyclerView.setLayoutManager(new LinearLayoutManager(ViewAlaram.this));
                recyclerView.setAdapter(adapter);

            }

            @Override
            public void onCancelled(@NonNull DatabaseError error)
            {

            }
        });




    }
}