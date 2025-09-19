package com.example.ngo_app.ui.dashboard;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.ngo_app.databinding.FragmentDashboardBinding;
import com.example.ngo_app.ui.campaign.campaignAdapter;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DashboardFragment extends Fragment {

    private FragmentDashboardBinding binding;
    private RecyclerView recyclerView;
    private campaignAdapter campaignadapter;
    private List<Map<String, Object>> campaignList;
    private int campaignCount;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        DashboardViewModel dashboardViewModel =
                new ViewModelProvider(this).get(DashboardViewModel.class);

        binding = FragmentDashboardBinding.inflate(inflater, container, false);
        View root = binding.getRoot();


        recyclerView = binding.campaignRecyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        campaignList = new ArrayList<>();

        FirebaseFirestore db = FirebaseFirestore.getInstance();
        CollectionReference campaigns = db.collection("campaigns");
        campaigns.document("campaignCount").get().addOnSuccessListener(new OnSuccessListener<DocumentSnapshot>() {
            @Override
            public void onSuccess(DocumentSnapshot snapshot) {
                campaignCount = snapshot.getLong("count").intValue(); // Assuming "count" field is of type Long

                for (int i = 0; i < campaignCount; i++) {
                    String campaignId = "campaign" + i;

                    campaigns.document(campaignId).get().addOnSuccessListener(new OnSuccessListener<DocumentSnapshot>() {
                        @Override
                        public void onSuccess(DocumentSnapshot snapshot) {
                            if (snapshot.exists()) {
                                Map<String, Object> campaignData = new HashMap<>();
                                campaignData.put("name", snapshot.getString("name"));
                                campaignData.put("description", snapshot.getString("description"));
                                campaignData.put("location", snapshot.getString("location"));
                                campaignData.put("date", snapshot.getString("date"));
                                campaignData.put("time", snapshot.getString("time"));

                                campaignList.add(campaignData);

                                campaignadapter.notifyDataSetChanged();
                            } else {
                                Toast.makeText(getContext(), "Document " + campaignId + " does not exist.", Toast.LENGTH_SHORT).show();
                            }
                        }
                    }).addOnFailureListener(new OnFailureListener() {
                        @Override
                        public void onFailure(@NonNull Exception e) {
                            Toast.makeText(getContext(), "Failed to fetch document " + campaignId + ": " + e.getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    });
                }
            }
        });

        campaignadapter = new campaignAdapter(campaignList);
        recyclerView.setAdapter(campaignadapter);

        return root;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
