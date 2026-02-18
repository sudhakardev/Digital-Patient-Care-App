package com.example.hospital;


import java.util.HashMap;
import java.util.Map;

public class User {

    public String PatientId;
    public String PatientName;
    public String PatientHealth;
    public String Date;


    public User(String PatientId, String PatientName,String PatientHealth,String Date) {
        this.PatientId = PatientId;
        this.PatientName = PatientName;
        this.PatientHealth=PatientHealth;
        this.Date=Date;
    }

    public User() {

    }


    public String getPatientId() {
        return PatientId;
    }

    public String getPatientName() {
        return PatientName;
    }
    public String getDate() {
        return Date;
    }

    public String getPatientHealth() {
        return PatientHealth;
    }

    public Map<String, Object> toMap() {
        HashMap<String, Object> result = new HashMap<>();
        result.put("PatientId", PatientId);
        result.put("PatientName", PatientName);
        result.put("PatientHealth", PatientHealth);
        result.put("Date", Date);
        return result;
    }
}
