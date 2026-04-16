package com.example.spacecolony.fragments;

import android.os.Bundle;
import android.view.*;
import android.widget.*;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.*;

import com.example.spacecolony.R;
import com.example.spacecolony.adapters.CrewAdapter;

import java.util.List;

import com.example.spacecolony.data.Storage;
import com.example.spacecolony.models.CrewMember;

public class SimulatorFragment extends Fragment {

    RecyclerView recyclerView;
    Button btnTrain;
    List<CrewMember> crew;

    CrewMember selected;

    public SimulatorFragment() {}

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_simulator, container, false);

        recyclerView = view.findViewById(R.id.recyclerSimulator);
        btnTrain = view.findViewById(R.id.btnTrain);

        crew = Storage.getInstance().getAllCrew();

        CrewAdapter adapter = new CrewAdapter(crew, cm -> selected = cm);

        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setAdapter(adapter);

        btnTrain.setOnClickListener(v -> {
            if (selected != null) {
                selected.train();
                Toast.makeText(getContext(), "Trained!", Toast.LENGTH_SHORT).show();
            }
        });

        return view;
    }
}