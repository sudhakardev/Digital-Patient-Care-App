package com.example.hospital;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.app.DatePickerDialog;
import android.os.Bundle;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.TimePicker;
import android.widget.Toast;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.Calendar;
import java.util.Map;


public class Alarm extends AppCompatActivity {
    private TimePicker timePicker;
    private Calendar calendar;

    private EditText editTextDatePicker;
    private  EditText LblAlarm;
    private Button setAlarmButton;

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
        setContentView(R.layout.activity_alarm);

        Button logout = findViewById(R.id.btnLogout);
        logout.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View view)
            {
                Intent intent = new Intent(Alarm.this, MainActivity.class);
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
                Intent intent = new Intent(Alarm.this, PatientLogin.class);
                startActivity(intent);
                finish();
            }
        });

        timePicker = findViewById(R.id.timePicker);
        calendar = Calendar.getInstance();
        editTextDatePicker = findViewById(R.id.editTextDatePicker);
        setAlarmButton=findViewById(R.id.setAlarmButton);
        LblAlarm = findViewById(R.id.LblAlarm);

        String patientId = PatientDataHolder.getInstance().getPatientId();

        editTextDatePicker.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                showDatePickerDialog();
            }
        });


        setAlarmButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                Calendar calendar = Calendar.getInstance();

                String date = editTextDatePicker.getText().toString();
                String name = LblAlarm.getText().toString();
                int hour = timePicker.getHour();
                int minute = timePicker.getMinute();
                String amPm;

                if (hour >= 0 && hour < 12)
                {
                    amPm = "AM";
                } else
                {
                    amPm = "PM";
                }

                String main=name+" -> "+date+" - "+hour+":"+minute+":"+amPm;

                PatientDataHolder.getInstance().setMainTime("1");

                DatabaseReference databaseReference = FirebaseDatabase.getInstance().getReference("user");
                SetAlarm alarm = new SetAlarm(main);
                Map<String, Object> alarmValues = alarm.toMap();
                String userId = String.valueOf(patientId);
                databaseReference.child(userId).child("Alarms").push().setValue(alarmValues);


                calendar.set(Calendar.HOUR_OF_DAY, hour);
                calendar.set(Calendar.MINUTE, minute);
                calendar.set(Calendar.SECOND, 0);
                AlarmManager alarmManager = (AlarmManager) getSystemService(Context.ALARM_SERVICE);
                Intent intent = new Intent(Alarm.this, AlarmReceiver.class);

                PendingIntent pendingIntent = PendingIntent.getBroadcast(Alarm.this, 0, intent, PendingIntent.FLAG_IMMUTABLE);
                alarmManager.set(AlarmManager.RTC_WAKEUP, calendar.getTimeInMillis(), pendingIntent);
//                showSuccessDialog();
                Toast.makeText(Alarm.this, "Alarm Added successful!", Toast.LENGTH_SHORT).show();


            }
        });

    }

    private void showDatePickerDialog()
    {
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int dayOfMonth = calendar.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePickerDialog = new DatePickerDialog(this,
                new DatePickerDialog.OnDateSetListener()
                {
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


    public void setAlarm(View view) {

    }


}