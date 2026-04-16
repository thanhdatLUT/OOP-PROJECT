package com.example.spacecolony.models;

public class Pilot extends CrewMember {
    public static final int default_skill = 5;
    public static final int default_resilience = 4;
    public static final int default_max_energy = 20;
    public static final String COLOR = "#1565C0";

    public Pilot(String name) {
        super(name, "Pilot", default_skill, default_resilience, default_max_energy);
    }

    public Pilot(int id, String name, int skill, int resilience, int experience,
                 int energy, int maxEnergy, String location,
                 int missionsCompleted, int missionsWon, int trainingSessions) {
        super(id, name, "Pilot", skill, resilience, experience, energy, maxEnergy,
                location, missionsCompleted, missionsWon, trainingSessions);
    }

    @Override
    public int getSpecialBonus(String missionType) {
        if (missionType == null) return 0;

        if (missionType.equals("Asteroid Field") || missionType.equals("Emergency Escape")) {
            return 2;
        }
        return 0;
    }

    @Override
    public String getColor() {
        return COLOR;
    }
}
