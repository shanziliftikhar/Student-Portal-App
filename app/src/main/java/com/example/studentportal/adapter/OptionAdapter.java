package com.example.studentportal.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.studentportal.R;

import java.util.List;

public class OptionAdapter extends RecyclerView.Adapter<OptionAdapter.VH> {

    public static class OptionItem {
        public final int iconRes;
        public final String title;
        public final String subtitle;
        public final String action;

        public OptionItem(int iconRes, String title, String subtitle, String action) {
            this.iconRes = iconRes;
            this.title = title;
            this.subtitle = subtitle;
            this.action = action;
        }
    }

    public interface Listener {
        void onClick(OptionItem item);
    }

    private final List<OptionItem> items;
    private final Listener listener;

    public OptionAdapter(List<OptionItem> items, Listener listener) {
        this.items = items;
        this.listener = listener;
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_option, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH holder, int position) {
        OptionItem it = items.get(position);
        holder.icon.setImageResource(it.iconRes);
        holder.title.setText(it.title);
        holder.subtitle.setText(it.subtitle);

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) listener.onClick(it);
        });
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class VH extends RecyclerView.ViewHolder {
        ImageView icon;
        TextView title;
        TextView subtitle;

        VH(@NonNull View itemView) {
            super(itemView);
            icon = itemView.findViewById(R.id.optionIcon);
            title = itemView.findViewById(R.id.optionTitle);
            subtitle = itemView.findViewById(R.id.optionSubtitle);
        }
    }
}
