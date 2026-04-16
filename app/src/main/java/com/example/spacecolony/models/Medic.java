package com.example.spacecolony.models;

public class Medic extends CrewMember {
    public static final int default_skill = 7;
    public static final int default_resilience = 2;
    public static final int default_max_energy = 18;
    public static final String COLOR = "#388E3C"; // Green

    public Medic(String name) {
        super(name, "Medic", default_skill, default_resilience, default_max_energy);
    }

    public Medic(int id, String name, int skill, int resilience, int experience,
                 int energy, int maxEnergy, String location,
                 int missionsCompleted, int missionsWon, int trainingSessions) {
        super(id, name, "Medic", skill, resilience, experience, energy, maxEnergy,
                location, missionsCompleted, missionsWon, trainingSessions);
    }

    @Override
    public int getSpecialBonus(String missionType) {
        if (missionType == null) return 0;

        // Bonus for medical emergencies
        if (missionType.equals("Biological Hazard") || missionType.equals("Rescue Survivors")) {
            return 2;
        }
        return 0;
    }

    @Override
    public String getColor() {
        return COLOR;
    }
}