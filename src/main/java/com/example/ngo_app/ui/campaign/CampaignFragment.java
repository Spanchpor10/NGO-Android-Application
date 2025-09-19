package com.example.ngo_app.ui.campaign;

import androidx.cardview.widget.CardView;

import android.graphics.Color;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.TimePicker;
import android.widget.Toast;

import com.example.ngo_app.MainActivity;
import com.example.ngo_app.R;
import com.example.ngo_app.databinding.FragmentCampaignBinding;
import com.example.ngo_app.ui.dashboard.DashboardFragment;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.Inflater;


public class CampaignFragment extends Fragment {

    private FragmentCampaignBinding binding;


    private CampaignViewModel mViewModel;
    private CardView timeCard;
    private CardView dateCard;
    private TextView selectDate;
    private TextView selectTime;
    private CardView dateTimeCard;
    private CardView dateTimeBG;
    private CardView addCampaign;
    private Button joinCampagin;
    private EditText campaignName;
    private EditText campaignDescription;
    private AutoCompleteTextView location;
    private RadioButton forVolunteer;
    private RadioButton forAnyone;
    private RadioButton forNgo;
    private RadioGroup radioGroup;
    private String[] locations;
    private Button confirmButton;
    String date;
    String time;

    private long campaignCount;
    private List<String> campaignList;
    private RecyclerView recyclerView;
    private FirebaseDatabase firebaseDatabase;
    private com.example.ngo_app.ui.campaign.campaignAdapter campaignadapter;

    public static CampaignFragment newInstance() {
        return new CampaignFragment();
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {


        binding = FragmentCampaignBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

//        View campaignListLayout= inflater.inflate(R.layout.fragment_dashboard,container,false);
//        recyclerView = campaignListLayout.findViewById(R.id.campaignRecyclerView);
        campaignList = new ArrayList<>();
//        campaignadapter = new campaignAdapter(campaignList);
//        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
//        recyclerView.setAdapter(campaignadapter);

        firebaseDatabase=FirebaseDatabase.getInstance();
        DatabaseReference databaseReference = FirebaseDatabase.getInstance().getReference();
        DashboardFragment receiverFragment = new DashboardFragment();
        DatePicker datePicker=binding.datePicker;
        TimePicker timePicker=binding.timePicker;
        int month=datePicker.getMonth()+1;
        date=datePicker.getDayOfMonth()+"/"+month+"/"+datePicker.getYear();        time=timePicker.getHour()+":"+timePicker.getMinute();
        confirmButton=binding.confirmButton;
        dateTimeBG=binding.dateTimeBG;
        dateCard=binding.dateCard;
        timeCard=binding.timeCard;
        selectDate=binding.selectDate;
        selectTime=binding.selectTime;
        dateTimeCard=binding.dateTImeCard;
        dateTimeCard.setVisibility(View.GONE);
        addCampaign=binding.addCampaignButton;
        campaignName=binding.campaignName;
        campaignDescription=binding.campaignDescription;
        location=binding.campaignLocation;
        forVolunteer=binding.forVolunteer;
        forNgo=binding.forNgo;
        forAnyone=binding.forAnyone;
        radioGroup=binding.radioGroup;
        locations= new String[]{"Sadashiv peth", "Kothrud", "Narayan peth", "Sahakar nagar", "Pimpri chinchwad", "Aranyeshwar", "Taljai", "Parvati", "Kondhwa", "Shaniwar wada", "Kasba peth", "Anandnagar"};
        ArrayAdapter<String> adapter=new ArrayAdapter<>(getActivity(),android.R.layout.select_dialog_item,locations);
        location.setAdapter(adapter);



        confirmButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                int month=datePicker.getMonth()+1;
                date=datePicker.getDayOfMonth()+"/"+month+"/"+datePicker.getYear();
                time=timePicker.getHour()+":"+timePicker.getMinute();
                Toast.makeText(getContext(),date.toString()+"\n"+time.toString(),Toast.LENGTH_LONG).show();
                dateTimeCard.setVisibility(View.GONE);
                dateTimeBG.setCardBackgroundColor(Color.GREEN);
            }
        });





        forAnyone.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean b) {
                forAnyone.setChecked(!b);
            }
        });

        forVolunteer.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean b) {
                forVolunteer.setChecked(!b);
            }
        });

        forNgo.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean b) {
                forNgo.setChecked(!b);
            }
        });

        timeCard.setOnClickListener(view ->  {

                if(timePicker.getVisibility()==View.VISIBLE){
                    dateTimeCard.setVisibility(View.GONE);
                    selectTime.setTextColor(Color.BLACK);
                    timePicker.setVisibility(View.INVISIBLE);
                    datePicker.setVisibility(View.VISIBLE);
//                    selectDate.setTextColor(Color.parseColor("#FFFEC007"));

                }
                else if(timePicker.getVisibility()==View.INVISIBLE) {
                    dateTimeCard.setVisibility(View.VISIBLE);
                    if(datePicker.getVisibility()==View.VISIBLE){
                        datePicker.setVisibility(View.INVISIBLE);
                    }
                    selectTime.setTextColor(Color.parseColor("#FFFEC007"));
                    selectDate.setTextColor(Color.BLACK);
                    timePicker.setVisibility(View.VISIBLE);
                }

        });

        dateCard.setOnClickListener(view ->  {

                if(datePicker.getVisibility()==View.VISIBLE){
                    dateTimeCard.setVisibility(View.GONE);
                    selectDate.setTextColor(Color.BLACK);
                    datePicker.setVisibility(View.INVISIBLE);
                    timePicker.setVisibility(View.VISIBLE);
//                    selectTime.setTextColor(Color.parseColor("#FFFEC007"));

                }
                else if(datePicker.getVisibility()==View.INVISIBLE) {
                    dateTimeCard.setVisibility(View.VISIBLE);
                    if(timePicker.getVisibility()==View.VISIBLE){
                        timePicker.setVisibility(View.INVISIBLE);
                    }
                    selectDate.setTextColor(Color.parseColor("#FFFEC007"));
                    selectTime.setTextColor(Color.BLACK);
                    datePicker.setVisibility(View.VISIBLE);
                }

        });



        addCampaign.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String name = campaignName.getText().toString();
                String description = campaignDescription.getText().toString();
                String location1 = location.getText().toString();
                int checkedRadioButtonId = radioGroup.getCheckedRadioButtonId();
                RadioButton temp = view.findViewById(checkedRadioButtonId);

                FirebaseFirestore db = FirebaseFirestore.getInstance();
                CollectionReference campaigns = db.collection("campaigns");

                campaigns.document("campaignCount").get().addOnSuccessListener(new OnSuccessListener<DocumentSnapshot>() {
                    @Override
                    public void onSuccess(DocumentSnapshot snapshot) {
                        long campaignCount = snapshot.getLong("count");
                        Toast.makeText(getContext(), String.valueOf(campaignCount), Toast.LENGTH_SHORT).show();

                        // Increment the count and add the new campaign
                        long newCount = campaignCount + 1;

                        Map<String, Object> countData = new HashMap<>();
                        countData.put("count", newCount);
                        campaigns.document("campaignCount").set(countData).addOnCompleteListener(new OnCompleteListener<Void>() {
                            @Override
                            public void onComplete(@NonNull Task<Void> task) {
                                if (task.isSuccessful()) {
                                    Toast.makeText(getContext(), "Campaign count updated successfully!", Toast.LENGTH_SHORT).show();

                                    // Add the new campaign after updating the count
                                    Map<String, Object> campaignData = new HashMap<>();
                                    campaignData.put("name", name);
                                    campaignData.put("description", description);
                                    campaignData.put("location", location1);
                                    campaignData.put("date", date);
                                    campaignData.put("time", time);

                                    campaigns.document("campaign" + campaignCount).set(campaignData).addOnCompleteListener(new OnCompleteListener<Void>() {
                                        @Override
                                        public void onComplete(@NonNull Task<Void> task) {
                                            if (task.isSuccessful()) {
                                                Toast.makeText(getContext(), "Campaign added successfully!", Toast.LENGTH_SHORT).show();
                                            } else {
                                                Toast.makeText(getContext(), "Failed to add campaign", Toast.LENGTH_SHORT).show();
                                            }
                                        }
                                    });
                                } else {
                                    Toast.makeText(getContext(), "Failed to update campaign count", Toast.LENGTH_SHORT).show();
                                }
                            }
                        });
                    }
                });

                campaignName.setText(null);
                campaignDescription.setText(null);
                location.setText(null);
                radioGroup.clearCheck();
            }
        });



        return root;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }


    public void addSampleData(@NonNull String name) {
        if(!name.isEmpty()) {
            campaignList.add(name);
            Toast.makeText(getContext(), name, Toast.LENGTH_SHORT).show();
        }
        else
            Toast.makeText(getContext(), "didnt get it", Toast.LENGTH_SHORT).show();


        // Notify the adapter that the data set has changed
        campaignadapter.notifyDataSetChanged();
    }


    // Add sample donation data (replace with your actual data)


}