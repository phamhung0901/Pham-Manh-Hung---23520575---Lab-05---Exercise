package com.example.alarmapplication;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class AlarmAdapter extends RecyclerView.Adapter<AlarmAdapter.AlarmViewHolder> {

    private List<Alarm> alarmList;

    public AlarmAdapter(List<Alarm> alarmList) {
        this.alarmList = alarmList;
    }

    @NonNull
    @Override
    public AlarmViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_alarm, parent, false);
        return new AlarmViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AlarmViewHolder holder, int position) {
        Alarm alarm = alarmList.get(position);
        holder.tvTime.setText(alarm.getTime());
        holder.tvLabel.setText(alarm.getLabel());
        holder.tvDays.setText(alarm.getDaysFormatted());
        
        if (alarm.isActive()) {
            holder.ivStatus.setAlpha(1.0f);
        } else {
            holder.ivStatus.setAlpha(0.3f);
        }
    }

    @Override
    public int getItemCount() {
        return alarmList.size();
    }

    public static class AlarmViewHolder extends RecyclerView.ViewHolder {
        TextView tvTime, tvLabel, tvDays;
        ImageView ivStatus;

        public AlarmViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTime = itemView.findViewById(R.id.tv_alarm_time);
            tvLabel = itemView.findViewById(R.id.tv_alarm_label);
            tvDays = itemView.findViewById(R.id.tv_alarm_days);
            ivStatus = itemView.findViewById(R.id.iv_alarm_status);
        }
    }
}
