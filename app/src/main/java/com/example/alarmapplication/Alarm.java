package com.example.alarmapplication;

import java.io.Serializable;
import java.util.List;

public class Alarm implements Serializable {
    private String time;
    private String label;
    private List<String> days;
    private boolean isActive;

    public Alarm(String time, String label, List<String> days, boolean isActive) {
        this.time = time;
        this.label = label;
        this.days = days;
        this.isActive = isActive;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public List<String> getDays() {
        return days;
    }

    public void setDays(List<String> days) {
        this.days = days;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    public String getDaysFormatted() {
        if (days == null || days.isEmpty()) return "";
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < days.size(); i++) {
            sb.append(days.get(i));
            if (i < days.size() - 1) {
                sb.append(" ");
            }
        }
        return sb.toString();
    }
}
