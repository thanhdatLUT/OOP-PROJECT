package com.example.spacecolony.models;

public class Soldier extends CrewMember {
    public static final int default_skill = 9;
    public static final int default_resilience = 0;
    public static final int default_max_energy = 16;
    public static final String COLOR = "#B71C1C";

    public Soldier(String name) {
        super(name, "Soldier", default_skill, default_resilience, default_max_energy);
    }

    public Soldier(int id, String name, int skill, int resilience, int experience,
                   int energy, int maxEnergy, String location,
                   int missionsCompleted, int missionsWon, int trainingSessions) {
        super(id, name, "Soldier", skill, resilience, experience, energy, maxEnergy,
                location, missionsCompleted, missionsWon, trainingSessions);
    }


    @Override
    public int getSpecialBonus(String missionType) {
        if (missionType == null) return 0;
        switch (missionType) {
            case "Alien Attack":
            case "Pirate Boarding":
                return 2;
            default:
                return 0;
        }
    }

    @Override
    public String getColor() {
        return COLOR;
    }
}

