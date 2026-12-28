package com.savingtracker365.app;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import java.util.Calendar;

public class BootReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {
        if (!Intent.ACTION_BOOT_COMPLETED.equals(intent.getAction())) return;

        schedule(context, 7, 7001);
        schedule(context, 19, 7002);
    }

    private void schedule(Context context, int hour, int requestCode) {
        Calendar time = Calendar.getInstance();
        time.set(Calendar.HOUR_OF_DAY, hour);
        time.set(Calendar.MINUTE, 0);
        time.set(Calendar.SECOND, 0);
        time.set(Calendar.MILLISECOND, 0);

        if (time.getTimeInMillis() <= System.currentTimeMillis()) {
            time.add(Calendar.DAY_OF_YEAR, 1);
        }

        Intent reminder = new Intent(context, ReminderReceiver.class);
        reminder.putExtra("hour", hour);

        PendingIntent pending = PendingIntent.getBroadcast(
            context, requestCode, reminder,
            PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
        );

        AlarmManager alarm =
            (AlarmManager) context.getSystemService(Context.ALARM_SERVICE);

        alarm.setInexactRepeating(
            AlarmManager.RTC_WAKEUP,
            time.getTimeInMillis(),
            AlarmManager.INTERVAL_DAY,
            pending
        );
    }
}
