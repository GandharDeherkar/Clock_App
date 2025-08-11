package com.example.clock;

import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.fragment.app.Fragment;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.TimeZone;

public class WorldClockFragment extends Fragment {

    private TextView worldTimeTextView1, worldTimeTextView2;
    private String[] timeZoneIds = {"America/New_York", "Asia/Tokyo"}; // Time zones for New York and Tokyo
    private String[] cityNames = {"New York", "Tokyo"}; // City names for New York and Tokyo
    private Handler handler = new Handler(); // Handler to update every second

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        Log.d("WorldClockFragment", "onCreateView started.");
        // Inflate the layout for this fragment
        View rootView = inflater.inflate(R.layout.worldclockfragment, container, false);

        // Initialize TextViews for displaying world times
        worldTimeTextView1 = rootView.findViewById(R.id.worldTime1);
        worldTimeTextView2 = rootView.findViewById(R.id.worldTime2);

        // Start the process of updating the times for the cities
        updateTime();
        return rootView;
    }

    private void updateTime() {
        Log.d("WorldClockFragment", "updateTime started.");
        Runnable runnable = new Runnable() {
            @Override
            public void run() {
                for (int i = 0; i < timeZoneIds.length; i++) {
                    // Get the correct calendar for each time zone
                    TimeZone timeZone = TimeZone.getTimeZone(timeZoneIds[i]);
                    Calendar calendar = Calendar.getInstance(timeZone);  // Apply time zone correctly

                    // Manually adjust the time zone offset
                    int offsetMillis = timeZone.getOffset(calendar.getTimeInMillis());
                    calendar.add(Calendar.MILLISECOND, offsetMillis);  // Adjust by the time zone offset

                    // Use SimpleDateFormat to display time in HH:mm:ss format
                    SimpleDateFormat sdf = new SimpleDateFormat("HH:mm:ss"); // Format: HH:mm:ss
                    String time = sdf.format(calendar.getTime());

                    // Manually apply the time zone offset for debugging and logging
                    int offset = offsetMillis / (60 * 60 * 1000); // Offset in hours
                    Log.d("WorldClockFragment", "Applied Offset for " + cityNames[i] + ": " + offset + " hours");

                    // Log the actual time zone and updated time
                    Log.d("WorldClockFragment", "Updated time for " + cityNames[i] + ": " + time);
                    Log.d("WorldClockFragment", "Time Zone for " + cityNames[i] + ": " + timeZone.getID());

                    // Update the TextView for each city on the UI thread
                    final String finalTime = time;
                    final int index = i;

                    // Update the TextViews on the UI thread
                    if (getActivity() != null && isAdded()) {
                        getActivity().runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                if (index == 0) {
                                    worldTimeTextView1.setText(finalTime); // New York
                                } else if (index == 1) {
                                    worldTimeTextView2.setText(finalTime); // Tokyo
                                }
                            }
                        });
                    }
                }

                // Update the time every second
                handler.postDelayed(this, 1000); // Update every second
            }
        };
        handler.post(runnable);
    }
}
