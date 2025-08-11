package com.example.clock;

import android.annotation.SuppressLint;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.app.TimePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.TimePicker;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView alarmRecyclerView;
    private AlarmAdapter alarmAdapter;
    private List<Alarm> alarmList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize RecyclerView for displaying alarms
        alarmRecyclerView = findViewById(R.id.alarmListRecyclerView);
        alarmList = new ArrayList<>();
        alarmAdapter = new AlarmAdapter(alarmList);
        alarmRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        alarmRecyclerView.setAdapter(alarmAdapter);

        // Set Alarm button (FAB click listener)
        findViewById(R.id.fab).setOnClickListener(view -> {
            Log.d("MainActivity", "FAB clicked to set alarm.");
            Calendar calendar = Calendar.getInstance();
            int hour = calendar.get(Calendar.HOUR_OF_DAY);
            int minute = calendar.get(Calendar.MINUTE);

            TimePickerDialog timePickerDialog = new TimePickerDialog(
                    MainActivity.this,
                    (TimePicker view1, int selectedHour, int selectedMinute) -> {
                        calendar.set(Calendar.HOUR_OF_DAY, selectedHour);
                        calendar.set(Calendar.MINUTE, selectedMinute);
                        calendar.set(Calendar.SECOND, 0);

                        Alarm newAlarm = new Alarm(selectedHour, selectedMinute, true);
                        alarmList.add(newAlarm);
                        alarmAdapter.notifyItemInserted(alarmList.size() - 1);
                        setAlarm(calendar);
                    },
                    hour, minute, false
            );
            timePickerDialog.show();
        });

        // Other buttons (WorldClock, Stopwatch, Timer) setup as in original code
        findViewById(R.id.btnWorldClock).setOnClickListener(view -> {
            Log.d("MainActivity", "World Clock button clicked.");
            WorldClockFragment worldClockFragment = new WorldClockFragment();
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.fragmentContainer, worldClockFragment)
                    .commit();
        });

        findViewById(R.id.btnStopwatch).setOnClickListener(view -> {
            Log.d("MainActivity", "Stopwatch button clicked.");
            StopwatchFragment stopwatchFragment = new StopwatchFragment();
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.fragmentContainer, stopwatchFragment)
                    .commit();
        });

        findViewById(R.id.btnTimer).setOnClickListener(view -> {
            Log.d("MainActivity", "Timer button clicked.");
            TimerFragment timerFragment = new TimerFragment();
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.fragmentContainer, timerFragment)
                    .commit();
        });
    }

    // Method to set the alarm using AlarmManager
    @SuppressLint("ScheduleExactAlarm")
    private void setAlarm(Calendar calendar) {
        AlarmManager alarmManager = (AlarmManager) getSystemService(ALARM_SERVICE);
        Intent intent = new Intent(this, AlarmReceiver.class);

        PendingIntent pendingIntent = PendingIntent.getBroadcast(
                this,
                0,
                intent,
                PendingIntent.FLAG_IMMUTABLE // Required for Android 12+
        );

        alarmManager.setExact(
                AlarmManager.RTC_WAKEUP,
                calendar.getTimeInMillis(),
                pendingIntent
        );

        Log.d("MainActivity", "Alarm set for " +
                calendar.get(Calendar.HOUR_OF_DAY) + ":" + String.format("%02d", calendar.get(Calendar.MINUTE))
        );
        Toast.makeText(this, "Alarm set for " +
                        calendar.get(Calendar.HOUR_OF_DAY) + ":" + String.format("%02d", calendar.get(Calendar.MINUTE)),
                Toast.LENGTH_LONG).show();
    }

    // Alarm class to store alarm details
    public static class Alarm {
        private int hour;
        private int minute;
        private boolean isActive;

        public Alarm(int hour, int minute, boolean isActive) {
            this.hour = hour;
            this.minute = minute;
            this.isActive = isActive;
        }

        public int getHour() {
            return hour;
        }

        public void setHour(int hour) {
            this.hour = hour;
        }

        public int getMinute() {
            return minute;
        }

        public void setMinute(int minute) {
            this.minute = minute;
        }

        public boolean isActive() {
            return isActive;
        }

        public void setActive(boolean active) {
            isActive = active;
        }

        public String getTimeFormatted() {
            return String.format("%02d:%02d", hour, minute);
        }
    }

    // Adapter class for displaying alarms in RecyclerView
    public static class AlarmAdapter extends RecyclerView.Adapter<AlarmAdapter.AlarmViewHolder> {
        private List<Alarm> alarmList;

        public AlarmAdapter(List<Alarm> alarmList) {
            this.alarmList = alarmList;
        }

        @Override
        public AlarmViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.alarm_item, parent, false);
            return new AlarmViewHolder(view);
        }

        @Override
        public void onBindViewHolder(AlarmViewHolder holder, int position) {
            Alarm alarm = alarmList.get(position);
            holder.alarmTime.setText(alarm.getTimeFormatted());
            holder.alarmStatus.setText(alarm.isActive() ? "Rings once" : "Inactive");
            holder.alarmSwitch.setChecked(alarm.isActive());

            // Toggle switch to change alarm status
            holder.alarmSwitch.setOnCheckedChangeListener((buttonView, isChecked) -> {
                alarm.setActive(isChecked);
                notifyItemChanged(position);
            });
        }

        @Override
        public int getItemCount() {
            return alarmList.size();
        }

        // ViewHolder class for each alarm item
        public static class AlarmViewHolder extends RecyclerView.ViewHolder {
            TextView alarmTime, alarmStatus;
            Switch alarmSwitch;

            public AlarmViewHolder(View itemView) {
                super(itemView);
                alarmTime = itemView.findViewById(R.id.alarmTime);
                alarmStatus = itemView.findViewById(R.id.alarmStatus);
                alarmSwitch = itemView.findViewById(R.id.alarmSwitch);
            }
        }
    }
}
