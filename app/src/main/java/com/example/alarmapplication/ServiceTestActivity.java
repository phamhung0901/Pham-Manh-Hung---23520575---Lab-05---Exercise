package com.example.alarmapplication;

import android.Manifest;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ServiceTestActivity extends AppCompatActivity {

    private TextView tvResult;
    private BoundCounterService boundService;
    private boolean isBound = false;

    private ServiceConnection connection = new ServiceConnection() {
        @Override
        public void onServiceConnected(ComponentName className, IBinder service) {
            BoundCounterService.LocalBinder binder = (BoundCounterService.LocalBinder) service;
            boundService = binder.getService();
            isBound = true;
            tvResult.setText("Bound to service");
        }

        @Override
        public void onServiceDisconnected(ComponentName arg0) {
            isBound = false;
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_service_test);

        tvResult = findViewById(R.id.tv_result);

        findViewById(R.id.btn_start_bg).setOnClickListener(v -> {
            startService(new Intent(this, BackgroundCounterService.class));
            tvResult.setText("Background Service Started");
        });

        findViewById(R.id.btn_stop_bg).setOnClickListener(v -> {
            stopService(new Intent(this, BackgroundCounterService.class));
            tvResult.setText("Background Service Stopped");
        });

        findViewById(R.id.btn_start_fg).setOnClickListener(v -> {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                if (ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) {
                    ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.POST_NOTIFICATIONS}, 101);
                    return;
                }
            }
            startForegroundServiceDemo();
        });

        findViewById(R.id.btn_stop_fg).setOnClickListener(v -> {
            stopService(new Intent(this, ForegroundCounterService.class));
            tvResult.setText("Foreground Service Stopped");
        });

        findViewById(R.id.btn_bind).setOnClickListener(v -> {
            Intent intent = new Intent(this, BoundCounterService.class);
            bindService(intent, connection, Context.BIND_AUTO_CREATE);
        });

        findViewById(R.id.btn_unbind).setOnClickListener(v -> {
            if (isBound) {
                unbindService(connection);
                isBound = false;
                tvResult.setText("Unbound from service");
            }
        });

        findViewById(R.id.btn_get_count).setOnClickListener(v -> {
            if (isBound) {
                tvResult.setText("Current Count: " + boundService.getCount());
            } else {
                Toast.makeText(this, "Service not bound", Toast.LENGTH_SHORT).show();
            }
        });

        findViewById(R.id.btn_async_task).setOnClickListener(v -> {
            new MyAsyncTask().execute(10);
        });

        findViewById(R.id.btn_executor).setOnClickListener(v -> {
            runWithExecutor();
        });
    }

    private void startForegroundServiceDemo() {
        Intent intent = new Intent(this, ForegroundCounterService.class);
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
            startForegroundService(intent);
        } else {
            startService(intent);
        }
        tvResult.setText("Foreground Service Started");
    }

    // Part 2: AsyncTask
    private class MyAsyncTask extends AsyncTask<Integer, Integer, String> {
        @Override
        protected void onPreExecute() {
            tvResult.setText("AsyncTask started...");
        }

        @Override
        protected String doInBackground(Integer... params) {
            int limit = params[0];
            for (int i = 1; i <= limit; i++) {
                try {
                    Thread.sleep(500);
                    publishProgress(i);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
            return "AsyncTask Finished!";
        }

        @Override
        protected void onProgressUpdate(Integer... values) {
            tvResult.setText("AsyncTask progress: " + values[0]);
        }

        @Override
        protected void onPostExecute(String result) {
            tvResult.setText(result);
        }
    }

    // Part 2: ExecutorService & UI Update
    private void runWithExecutor() {
        tvResult.setText("Executor started...");
        ExecutorService executor = Executors.newSingleThreadExecutor();
        Handler handler = new Handler(Looper.getMainLooper());

        executor.execute(() -> {
            // Background work
            for (int i = 1; i <= 10; i++) {
                int finalI = i;
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                // Update UI
                handler.post(() -> tvResult.setText("Executor progress: " + finalI));
            }
            handler.post(() -> tvResult.setText("Executor Finished!"));
        });
    }

    @Override
    protected void onDestroy() {
        if (isBound) {
            unbindService(connection);
            isBound = false;
        }
        super.onDestroy();
    }
}
