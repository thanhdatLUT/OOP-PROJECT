package com.example.spacecolony.models;

public class Scientist extends CrewMember {
    // Standardizing the constants for Table 1
    public static final int default_skill = 8;
    public static final int default_resilience = 1;
    public static final int default_max_energy = 17;
    public static final String COLOR = "#7B1FA2"; // Purple

    // Constructor for recruiting a NEW Scientist
    public Scientist(String name) {
        super(name, "Scientist", default_skill, default_resilience, default_max_energy);
    }

    // Constructor for LOADING an existing Scientist
    public Scientist(int id, String name, int skill, int resilience, int experience,
                     int energy, int maxEnergy, String location,
                     int missionsCompleted, int missionsWon, int trainingSessions) {
        super(id, name, "Scientist", skill, resilience, experience, energy, maxEnergy,
                location, missionsCompleted, missionsWon, trainingSessions);
    }

    @Override
    public int getSpecialBonus(String missionType) {
        if (missionType == null) return 0;

        // Specialization Bonus logic
        if (missionType.equals("Data Retrieval") || missionType.equals("Specimen Analysis")) {
            return 2;
        }
        return 0;
    }

    @Override
    public String getColor() {
        return COLOR;
    }
}


