package com.example.clock;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Switch;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class AlarmAdapter extends RecyclerView.Adapter<AlarmAdapter.AlarmViewHolder> {
    private List<Alarm> alarmList;

    // Constructor to initialize the alarm list
    public AlarmAdapter(List<Alarm> alarmList) {
        this.alarmList = alarmList;
    }

    // Creates a new ViewHolder and inflates the alarm item layout
    @NonNull
    @Override
    public AlarmViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.alarm_item, parent, false);
        return new AlarmViewHolder(view);
    }

    // Binds data (time and status) to the views in the ViewHolder
    @Override
    public void onBindViewHolder(@NonNull AlarmViewHolder holder, int position) {
        Alarm alarm = alarmList.get(position);

        // Set the time and status for each alarm
        holder.alarmTime.setText(alarm.getTimeFormatted());
        holder.alarmStatus.setText(alarm.isActive() ? "Rings once" : "Inactive");

        // Set the state of the switch (checked or unchecked)
        holder.alarmSwitch.setChecked(alarm.isActive());

        // Listen for changes in the switch (to activate/deactivate the alarm)
        holder.alarmSwitch.setOnCheckedChangeListener((buttonView, isChecked) -> {
            alarm.setActive(isChecked);  // Update alarm's active status
            notifyItemChanged(position); // Refresh the item to reflect the updated state
        });
    }

    // Returns the number of alarms in the list
    @Override
    public int getItemCount() {
        return alarmList.size();
    }

    // ViewHolder class to hold references to the views in the layout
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
