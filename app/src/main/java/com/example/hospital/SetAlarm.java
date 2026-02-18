package com.example.hospital;
import java.util.HashMap;
import java.util.Map;
public class SetAlarm
{
    public String main;

    public SetAlarm(String main) {
        this.main = main;
    }

    public Map<String, Object> toMap()
    {
        HashMap<String, Object> result = new HashMap<>();
        result.put("Alarm", main);
        return result;
    }
}
