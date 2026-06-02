package com.example.alarmapplication;

import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;

import androidx.annotation.Nullable;

public class BoundCounterService extends Service {
    private final IBinder binder = new LocalBinder();
    private int count = 0;
    private boolean isRunning = true;

    public class LocalBinder extends Binder {
        BoundCounterService getService() {
            return BoundCounterService.this;
        }
    }

    @Override
    public void onCreate() {
        super.onCreate();
        new Thread(new Runnable() {
            @Override
            public void run() {
                while (isRunning) {
                    count++;
                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            }
        }).start();
    }

    @Nullable
    @Override
    public IBinder onBind(Intent intent) {
        return binder;
    }

    @Override
    public void onDestroy() {
        isRunning = false;
        super.onDestroy();
    }

    public int getCount() {
        return count;
    }
}
