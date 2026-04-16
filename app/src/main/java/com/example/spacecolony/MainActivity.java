package com.example.spacecolony;

import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.example.spacecolony.fragments.MissionFragment;
import com.example.spacecolony.fragments.QuartersFragment;
import com.example.spacecolony.fragments.SimulatorFragment;

public class MainActivity extends AppCompatActivity {

    Button btnQuarters, btnSimulator, btnMission;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnQuarters = findViewById(R.id.btnQuarters);
        btnSimulator = findViewById(R.id.btnSimulator);
        btnMission = findViewById(R.id.btnMission);

        // Default screen = Quarters
        loadFragment(new QuartersFragment());

        btnQuarters.setOnClickListener(v ->
                loadFragment(new QuartersFragment()));

        btnSimulator.setOnClickListener(v ->
                loadFragment(new SimulatorFragment()));

        btnMission.setOnClickListener(v ->
                loadFragment(new MissionFragment()));
    }

    private void loadFragment(Fragment fragment) {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragmentContainer, fragment)
                .commit();
    }