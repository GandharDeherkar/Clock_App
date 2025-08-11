package com.example.clock;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.fragment.app.Fragment;

public class TimerFragment extends Fragment {

    private TextView timerTime;
    private Button startStopButton, setTimeButton;
    private CountDownTimer countDownTimer;
    private long timeLeftInMillis = 60000; // Default 1 minute
    private boolean running = false;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        Log.d("TimerFragment", "onCreateView started.");
        // Inflate the layout for this fragment
        View rootView = inflater.inflate(R.layout.timerfragment, container, false);

        timerTime = rootView.findViewById(R.id.timerTime);
        startStopButton = rootView.findViewById(R.id.startStopButton);
        setTimeButton = rootView.findViewById(R.id.setTimeButton);

        startStopButton.setOnClickListener(view -> {
            if (running) {
                Log.d("TimerFragment", "Stop button clicked.");
                stopTimer();
            } else {
                Log.d("TimerFragment", "Start button clicked.");
                startTimer();
            }
        });

        setTimeButton.setOnClickListener(view -> {
            timeLeftInMillis = 300000; // Set time to 5 minutes
            Log.d("TimerFragment", "Time set to 5 minutes.");
            updateTimeDisplay();
        });

        return rootView;
    }

    private void startTimer() {
        Log.d("TimerFragment", "Starting timer with " + timeLeftInMillis + " ms.");
        countDownTimer = new CountDownTimer(timeLeftInMillis, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                Log.d("TimerFragment", "Tick: " + millisUntilFinished + " ms left");
                timeLeftInMillis = millisUntilFinished;
                updateTimeDisplay();
            }

            @Override
            public void onFinish() {
                Log.d("TimerFragment", "Timer finished.");
                timerTime.setText("00:00");
                running = false;
                startStopButton.setText("Start");
            }
        };
        countDownTimer.start();
        running = true;
        startStopButton.setText("Stop");
    }

    private void stopTimer() {
        Log.d("TimerFragment", "Stopping timer.");
        countDownTimer.cancel();
        running = false;
        startStopButton.setText("Start");
    }

    private void updateTimeDisplay() {
        int minutes = (int) (timeLeftInMillis / 1000) / 60;
        int seconds = (int) (timeLeftInMillis / 1000) % 60;
        timerTime.setText(String.format("%02d:%02d", minutes, seconds));
        Log.d("TimerFragment", "Updated timer time: " + minutes + ":" + seconds);
    }
}
