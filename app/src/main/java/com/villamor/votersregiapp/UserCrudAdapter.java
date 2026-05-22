package com.villamor.votersregiapp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class UserCrudAdapter extends RecyclerView.Adapter<UserCrudAdapter.ViewHolder> {

    private List<VoterAdapter.Voter> userList;
    private OnUserDeleteListener listener;

    public interface OnUserDeleteListener {
        void onDelete(String email);
    }

    public UserCrudAdapter(List<VoterAdapter.Voter> userList, OnUserDeleteListener listener) {
        this.userList = userList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_user_crud, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        VoterAdapter.Voter user = userList.get(position);
        holder.tvName.setText(user.name);
        holder.tvEmail.setText(user.email);
        holder.btnDelete.setOnClickListener(v -> listener.onDelete(user.email));
    }

    @Override
    public int getItemCount() {
        return userList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvEmail;
        ImageButton btnDelete;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvCrudName);
            tvEmail = itemView.findViewById(R.id.tvCrudEmail);
            btnDelete = itemView.findViewById(R.id.btnDeleteUser);
        }
    }
}
