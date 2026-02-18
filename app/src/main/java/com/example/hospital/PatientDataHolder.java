package com.example.hospital;

public class PatientDataHolder {
    private static PatientDataHolder instance;
    private String patientId;
    private String MainTime;

    private PatientDataHolder() {
    }

    public static PatientDataHolder getInstance() {
        if (instance == null) {
            instance = new PatientDataHolder();
        }
        return instance;
    }

    public String getPatientId() {
        return patientId;
    }
    public String getMainTime() {
        return MainTime;
    }

    public void setPatientId(String patientId) {
        this.patientId = patientId;
    }
    public void setMainTime(String MainTime) {
        this.MainTime = MainTime;
    }
}