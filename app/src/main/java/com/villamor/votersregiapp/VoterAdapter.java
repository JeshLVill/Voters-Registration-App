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
    private boolean isDeleteMode = false;
    private OnVoterDeleteListener deleteListener;

    public interface OnVoterDeleteListener {
        void onDelete(Voter voter);
    }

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

    public VoterAdapter(List<Voter> voterList, OnVoterDeleteListener deleteListener) {
        this.voterList = voterList;
        this.deleteListener = deleteListener;
    }

    public void setDeleteMode(boolean deleteMode) {
        this.isDeleteMode = deleteMode;
        notifyDataSetChanged();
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

        holder.btnDelete.setVisibility(isDeleteMode ? View.VISIBLE : View.GONE);
        holder.btnDelete.setOnClickListener(v -> {
            if (deleteListener != null) {
                deleteListener.onDelete(voter);
            }
        });
    }

    @Override
    public int getItemCount() {
        return voterList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvEmail, tvVoterId;
        android.widget.Button btnDelete;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvItemName);
            tvEmail = itemView.findViewById(R.id.tvItemEmail);
            tvVoterId = itemView.findViewById(R.id.tvItemVoterId);
            btnDelete = itemView.findViewById(R.id.btnItemDelete);
        }
    }
}
