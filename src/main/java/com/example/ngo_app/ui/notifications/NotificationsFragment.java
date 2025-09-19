package com.example.ngo_app.ui.notifications;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.ngo_app.R;
import com.example.ngo_app.databinding.FragmentNotificationsBinding;

import java.util.ArrayList;
import java.util.List;

public class NotificationsFragment extends Fragment {

    private FragmentNotificationsBinding binding;
    private RecyclerView recyclerView;
    private com.example.ngo_app.ui.notifications.DonationAdapter donationAdapter;
    private List<String> donationList;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        NotificationsViewModel notificationsViewModel =
                new ViewModelProvider(this).get(NotificationsViewModel.class);

        binding = FragmentNotificationsBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        // Initialize RecyclerView and DonationAdapter
        recyclerView = root.findViewById(R.id.RecyclerView);
        donationList = new ArrayList<>();
        donationAdapter = new com.example.ngo_app.ui.notifications.DonationAdapter(donationList);

        // Set RecyclerView layout manager and adapter
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setAdapter(donationAdapter);

        // Add sample data (replace with your actual donation data)
        addSampleData();

        return root;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }

    private void addSampleData() {
        // Add sample donation data (replace with your actual data)
        donationList.add("Donation 1");
        donationList.add("Donation 2");
        donationList.add("Donation 3");
        donationList.add("Donation 1");
        donationList.add("Donation 2");
        donationList.add("Donation 3");
        donationList.add("Donation 1");
        donationList.add("Donation 2");
        donationList.add("Donation 3");
        donationList.add("Donation 1");
        donationList.add("Donation 2");
        donationList.add("Donation 3");
        donationList.add("Donation 1");
        donationList.add("Donation 2");
        donationList.add("Donation 3");
        donationList.add("Donation 1");
        donationList.add("Donation 2");
        donationList.add("Donation 3");
        donationList.add("Donation 1");
        donationList.add("Donation 2");
        donationList.add("Donation 3");





        // Add more donations as needed

        // Notify the adapter that the data set has changed
        donationAdapter.notifyDataSetChanged();
    }
}
