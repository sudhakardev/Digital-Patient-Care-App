package com.example.hospital;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.media.MediaPlayer;


public class AlarmReceiver extends BroadcastReceiver
{
    @Override
    public void onReceive(Context context, Intent intent)
    {
        String MainTime = PatientDataHolder.getInstance().getMainTime();
        if (MainTime.equals("1"))
        {
            playAlarm(context);
        }
    }

    private void playAlarm(Context context) {
        try {
            MediaPlayer mediaPlayer = MediaPlayer.create(context, R.raw.alarm_sound);
            mediaPlayer.start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
