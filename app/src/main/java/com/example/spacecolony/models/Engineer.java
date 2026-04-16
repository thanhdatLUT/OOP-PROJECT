package com.example.spacecolony.models;

public class Engineer extends CrewMember {
    public static final int default_skill = 6;
    public static final int default_resilience = 3;
    public static final int default_max_energy = 19;
    public static final String COLOR = "#FBC02D"; // Yellow

    public Engineer(String name) {
        super(name, "Engineer", default_skill, default_resilience, default_max_energy);
    }

    public Engineer(int id, String name, int skill, int resilience, int experience,
                    int energy, int maxEnergy, String location,
                    int missionsCompleted, int missionsWon, int trainingSessions) {
        super(id, name, "Engineer", skill, resilience, experience, energy, maxEnergy,
                location, missionsCompleted, missionsWon, trainingSessions);
    }

    @Override
    public int getSpecialBonus(String missionType) {
        if (missionType == null) return 0;

        // Bonus for technical tasks
        if (missionType.equals("Repair Station") || missionType.equals("System Maintenance")) {
            return 2;
        }
        return 0;
    }

    @Override
    public String getColor() {
        return COLOR;
    }
}