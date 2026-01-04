package com.example.studentportal.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.studentportal.R;
import com.example.studentportal.model.AttendanceRow;

import java.util.List;

public class AttendanceAdapter extends RecyclerView.Adapter<AttendanceAdapter.VH> {

    private final List<AttendanceRow> items;

    public AttendanceAdapter(List<AttendanceRow> items) {
        this.items = items;
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_attendance, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH holder, int position) {
        AttendanceRow row = items.get(position);
        holder.subject.setText(row.subjectName);
        holder.counts.setText(row.attended + "/" + row.total);
        int pct = row.percentage();
        holder.percent.setText(pct + "%");
        holder.progress.setProgress(pct);
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class VH extends RecyclerView.ViewHolder {
        TextView subject, counts, percent;
        ProgressBar progress;

        VH(@NonNull View itemView) {
            super(itemView);
            subject = itemView.findViewById(R.id.attSubject);
            counts = itemView.findViewById(R.id.attCounts);
            percent = itemView.findViewById(R.id.attPercent);
            progress = itemView.findViewById(R.id.attProgress);
        }
    }
}
