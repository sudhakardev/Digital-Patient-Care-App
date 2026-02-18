package com.example.hospital;

import java.util.HashMap;
import java.util.Map;

public class Appointment
{
    public String date;
    public String feedback;
    public String rating;

    public Appointment() {
    }

    public Appointment(String date, String feedback, String rating) {
        this.date = date;
        this.feedback = feedback;
        this.rating = rating;
    }

    public Map<String, Object> toMap() {
        HashMap<String, Object> result = new HashMap<>();
        result.put("date", date);
        result.put("rating", rating);
        result.put("feedback", feedback);
        return result;
    }
}