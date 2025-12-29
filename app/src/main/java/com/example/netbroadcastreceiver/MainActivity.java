package com.example.netbroadcastreceiver;

import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.os.Bundle;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.util.concurrent.Executors;

public class MainActivity extends AppCompatActivity
        implements NetworkReceiver.NetworkListener {

    private NetworkReceiver receiver;
    private AppDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        db = AppDatabase.getInstance(this);
        receiver = new NetworkReceiver(this);
    }

    @Override
    protected void onResume() {
        super.onResume();
        registerReceiver(
                receiver,
                new IntentFilter(ConnectivityManager.CONNECTIVITY_ACTION)
        );
    }

    @Override
    protected void onPause() {
        super.onPause();
        unregisterReceiver(receiver);
    }

    @Override
    public void onNetworkChanged(String status) {
        showStatusDialog(status);
        saveStatus(status);
    }

    private void showStatusDialog(String status) {
        new AlertDialog.Builder(this)
                .setTitle("Network Status")
                .setMessage(status)
                .setPositiveButton("OK", null)
                .show();
    }

    private void saveStatus(String status) {
        Executors.newSingleThreadExecutor().execute(() -> {
            db.networkStatusDao()
                    .insert(new NetworkStatusEntity(status));
        });
    }
}
