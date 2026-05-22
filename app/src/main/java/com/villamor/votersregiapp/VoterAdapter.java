package com.villamor.votersregiapp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class VoterAdapter extends RecyclerView.Adapter<VoterAdapter.ViewHolder> {

    private List<Voter> voterList;

    public static class Voter {
        String name, email, voterId;
        Voter(String name, String email, String voterId) {
            this.name = name;
            this.email = email;
            this.voterId = voterId;
        }
    }

    public VoterAdapter(List<Voter> voterList) {
        this.voterList = voterList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_voter, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Voter voter = voterList.get(position);
        holder.tvName.setText("Name: " + voter.name);
        holder.tvEmail.setText("Email: " + voter.email);
        holder.tvVoterId.setText("Voter ID: " + voter.voterId);
    }

    @Override
    public int getItemCount() {
        return voterList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvEmail, tvVoterId;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvItemName);
            tvEmail = itemView.findViewById(R.id.tvItemEmail);
            tvVoterId = itemView.findViewById(R.id.tvItemVoterId);
        }
    }
}
