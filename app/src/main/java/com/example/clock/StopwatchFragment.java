package com.example.clock;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.fragment.app.Fragment;

public class StopwatchFragment extends Fragment {

    private TextView stopwatchTime;
    private Button startStopButton, resetButton;
    private Handler handler = new Handler();
    private long startTime = 0;
    private long timeInMillis = 0;
    private boolean running = false;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        Log.d("StopwatchFragment", "onCreateView started.");
        // Inflate the layout for this fragment
        View rootView = inflater.inflate(R.layout.stopwatchfragment, container, false);

        stopwatchTime = rootView.findViewById(R.id.stopwatchTime);
        startStopButton = rootView.findViewById(R.id.startStopButton);
        resetButton = rootView.findViewById(R.id.resetButton);

        startStopButton.setOnClickListener(view -> {
            if (running) {
                Log.d("StopwatchFragment", "Stop button clicked.");
                stopStopwatch();
            } else {
                Log.d("StopwatchFragment", "Start button clicked.");
                startStopwatch();
            }
        });

        resetButton.setOnClickListener(view -> {
            Log.d("StopwatchFragment", "Reset button clicked.");
            resetStopwatch();
        });

        return rootView;
    }

    private void startStopwatch() {
        Log.d("StopwatchFragment", "Starting stopwatch.");
        running = true;
        startTime = System.currentTimeMillis() - timeInMillis;
        handler.postDelayed(updateTimer, 0);
        startStopButton.setText("Stop");
    }

    private void stopStopwatch() {
        Log.d("StopwatchFragment", "Stopping stopwatch.");
        running = false;
        timeInMillis = System.currentTimeMillis() - startTime;
        handler.removeCallbacks(updateTimer);
        startStopButton.setText("Start");
    }

    private void resetStopwatch() {
        Log.d("StopwatchFragment", "Resetting stopwatch.");
        timeInMillis = 0;
        if (!running) {
            stopwatchTime.setText("00:00:00");
        }
    }

    private Runnable updateTimer = new Runnable() {
        @Override
        public void run() {
            long elapsedMillis = System.currentTimeMillis() - startTime;
            int seconds = (int) (elapsedMillis / 1000) % 60;
            int minutes = (int) ((elapsedMillis / (1000 * 60)) % 60);
            int hours = (int) ((elapsedMillis / (1000 * 60 * 60)) % 24);
            stopwatchTime.setText(String.format("%02d:%02d:%02d", hours, minutes, seconds));
            Log.d("StopwatchFragment", "Updated stopwatch time: " + hours + ":" + minutes + ":" + seconds);
            handler.postDelayed(this, 1000);
        }
    };
}
