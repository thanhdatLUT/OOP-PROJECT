package com.example.spacecolony.fragments;

import android.os.Bundle;
import android.view.*;
import android.widget.*;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.spacecolony.R;
import com.example.spacecolony.adapters.CrewAdapter;

import java.util.ArrayList;
import java.util.List;

import com.example.spacecolony.data.Storage;
import logic.MissionControl;
import com.example.spacecolony.models.CrewMember;

public class MissionFragment extends Fragment {

    RecyclerView recyclerView;
    CrewAdapter adapter;
    Button btnStart;
    TextView txtLog;

    List<CrewMember> crewList = new ArrayList<>();
    List<CrewMember> selected = new ArrayList<>();

    public MissionFragment() {}

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_mission, container, false);

        recyclerView = view.findViewById(R.id.recyclerMission);
        btnStart = view.findViewById(R.id.btnStartMission);
        txtLog = view.findViewById(R.id.txtMissionLog);

        crewList = Storage.getInstance().getAllCrew();

        adapter = new CrewAdapter(crewList, cm -> {
            if (selected.contains(cm)) {
                selected.remove(cm);
            } else {
                if (selected.size() < 2) selected.add(cm);
            }
        });

        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setAdapter(adapter);

        btnStart.setOnClickListener(v -> {
            if (selected.size() < 2) {
                txtLog.setText("Select 2 crew!");
                return;
            }

            String result = MissionControl.startMission(selected.get(0), selected.get(1));
            txtLog.setText(result);
            selected.clear();
        });

        return view;
    }
}