package com.example.spacecolony.adapters;

import android.graphics.Color;
import android.view.*;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import com.example.spacecolony.models.CrewMember;

public class CrewAdapter extends RecyclerView.Adapter<CrewAdapter.ViewHolder> {

    public interface OnClickListener {
        void onClick(CrewMember cm);
    }

    private List<CrewMember> list;
    private OnClickListener listener;

    public CrewAdapter(List<CrewMember> list, OnClickListener listener) {
        this.list = list;
        this.listener = listener;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView txt;

        public ViewHolder(View v) {
            super(v);
            txt = v.findViewById(android.R.id.text1);
        }
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(android.R.layout.simple_list_item_1, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        CrewMember cm = list.get(position);
        holder.txt.setText(cm.toString());

        holder.itemView.setOnClickListener(v -> listener.onClick(cm));
    }

    @Override
    public int getItemCount() {
        return list.size();
    }
}