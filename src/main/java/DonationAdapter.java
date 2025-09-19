package com.example.ngo_app.ui.notifications;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.ngo_app.R;

import java.util.List;

public class DonationAdapter extends RecyclerView.Adapter<DonationAdapter.DonationViewHolder> {

    private List<String> donationList;

    public DonationAdapter(List<String> donationList) {
        this.donationList = donationList;
    }

    @NonNull
    @Override
    public DonationViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.donations_layout, parent, false);
        return new DonationViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull DonationViewHolder holder, int position) {
        String donationInfo = donationList.get(position);
        holder.donationTextView.setText(donationInfo);
    }

    @Override
    public int getItemCount() {
        return donationList.size();
    }

    public static class DonationViewHolder extends RecyclerView.ViewHolder {
        public TextView donationTextView;

        public DonationViewHolder(View itemView) {
            super(itemView);
            donationTextView = itemView.findViewById(R.id.donationTextView);
        }
    }
}
