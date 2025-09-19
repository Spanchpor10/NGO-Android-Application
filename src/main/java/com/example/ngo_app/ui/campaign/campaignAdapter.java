package com.example.ngo_app.ui.campaign;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.ngo_app.R;

import java.util.List;
import java.util.Map;

public class campaignAdapter extends RecyclerView.Adapter<campaignAdapter.CampaignViewHolder> {

    private List<Map<String, Object>> campaignList;

    public campaignAdapter(List<Map<String, Object>> campaignList) {
        this.campaignList = campaignList;
    }

    @NonNull
    @Override
    public CampaignViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.campaign_layout, parent, false);
        return new CampaignViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull CampaignViewHolder holder, int position) {
        Map<String, Object> campaignData = campaignList.get(position);

        String campaignName = campaignData.get("name").toString();
        String campaignDescription = campaignData.get("description").toString();
        String campaignDate = campaignData.get("date").toString();
        String campaignTime = campaignData.get("time").toString();
        String campaignLocation = campaignData.get("location").toString();

        holder.campaignNameText.setText(campaignName);
        holder.campaignDateText.setText("Date: "+campaignDate);
        holder.campaignTimeText.setText("Time: "+campaignTime);
        holder.campaignDescriptionText.setText("Description: "+campaignDescription);
        holder.campaignLocationText.setText("Venue: "+campaignLocation);
    }

    @Override
    public int getItemCount() {
        return campaignList.size();
    }

    public static class CampaignViewHolder extends RecyclerView.ViewHolder {
        public TextView campaignNameText;
        public TextView campaignDateText;
        public TextView campaignTimeText;
        public TextView campaignLocationText;
        public TextView campaignDescriptionText;

        public CampaignViewHolder(View itemView) {
            super(itemView);
            campaignNameText = itemView.findViewById(R.id.campaignNameText);
            campaignDateText = itemView.findViewById(R.id.campaignDateText);
            campaignTimeText = itemView.findViewById(R.id.campaignTimeText);
            campaignLocationText = itemView.findViewById(R.id.campaignLocationText);
            campaignDescriptionText = itemView.findViewById(R.id.campaignDescriptionText);
        }
    }
}
