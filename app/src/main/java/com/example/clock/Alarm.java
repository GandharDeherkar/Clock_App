package com.example.clock;

public class Alarm {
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

    public void setActive(Object active) {
        isActive = (boolean) active;
    }

    public String getTimeFormatted() {
        return String.format("%02d:%02d", hour, minute);
    }
}
