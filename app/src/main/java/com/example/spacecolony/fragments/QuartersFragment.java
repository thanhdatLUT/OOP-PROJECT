package com.example.spacecolony.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.spacecolony.R;
import com.example.spacecolony.adapters.CrewAdapter;
import com.example.spacecolony.data.Storage;
import com.example.spacecolony.models.CrewMember;
import com.example.spacecolony.models.Engineer;
import com.example.spacecolony.models.Medic;
import com.example.spacecolony.models.Pilot;
import com.example.spacecolony.models.Scientist;
import com.example.spacecolony.models.Soldier;

public class QuartersFragment extends Fragment {

    private CrewAdapter adapter;
    private EditText editName;
    private Spinner spinnerSpec;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_quarters, container, false);

        // 1. Setup Recruitment UI
        editName = view.findViewById(R.id.editName);
        spinnerSpec = view.findViewById(R.id.spinnerSpec);
        Button btnRecruit = view.findViewById(R.id.btnRecruit);

        // Populate Spinner with classes
        String[] jobs = {"Pilot", "Soldier", "Scientist", "Medic", "Engineer"};
        ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(getContext(),
                android.R.layout.simple_spinner_item, jobs);
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerSpec.setAdapter(spinnerAdapter);

        // 2. Setup RecyclerView
        RecyclerView rv = view.findViewById(R.id.rvQuarters);
        rv.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new CrewAdapter(Storage.getInstance().getCrewInQuarters());
        rv.setAdapter(adapter);

        // 3. Handle Recruit Button Click
        btnRecruit.setOnClickListener(v -> handleRecruitment());

        return view;
    }

    private void handleRecruitment() {
        String name = editName.getText().toString().trim();
        String type = spinnerSpec.getSelectedItem().toString();

        if (name.isEmpty()) {
            Toast.makeText(getContext(), "Please enter a name", Toast.LENGTH_SHORT).show();
            return;
        }

        CrewMember newMember;
        // Logic to create the specific subclass
        switch (type) {
            case "Pilot":     newMember = new Pilot(name); break;
            case "Soldier":   newMember = new Soldier(name); break;
            case "Scientist": newMember = new Scientist(name); break;
            case "Medic":     newMember = new Medic(name); break;
            default:          newMember = new Engineer(name); break;
        }

        // Call the method from your UML diagram
        createCrewMember(newMember);

        // Clear UI and Refresh List
        editName.setText("");
        adapter.updateData(Storage.getInstance().getCrewInQuarters());
        Toast.makeText(getContext(), name + " joined the colony!", Toast.LENGTH_SHORT).show();
    }

    /**
     * Requirement from UML Diagram: Quarters creates the CrewMember
     */
    public void createCrewMember(CrewMember cm) {
        cm.setLocation("Quarters");
        Storage.getInstance().addCrewMember(cm);
    }

    @Override
    public void onResume() {
        super.onResume();
        if (adapter != null) {
            adapter.updateData(Storage.getInstance().getCrewInQuarters());
        }
    }
}