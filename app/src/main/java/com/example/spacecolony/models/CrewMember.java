package com.example.spacecolony.models;

public abstract class CrewMember {
    protected static int idCounter = 0;
    protected int id;

    protected String name;
    protected String specialization;
    protected int skill;
    protected int resilience;
    protected int experience;
    protected int energy;
    protected int maxEnergy;
    protected String location;
    protected int missionsCompleted;
    protected int missionsWon;
    protected int trainingSessions;

    public CrewMember(String name, String specialization, int skill, int resilience, int maxEnergy) {
        this.name = name;
        this.specialization = specialization;
        this.skill = skill;
        this.resilience = resilience;
        this.maxEnergy = maxEnergy;
        this.energy = maxEnergy;
        this.experience = 0;
        this.id = idCounter++;
        this.location = "Quarters";
    }

    public CrewMember(int id, String name, String specialization, int skill, int resilience,
                      int experience, int energy, int maxEnergy, String location,
                      int missionsCompleted, int missionsWon, int trainingSessions) {
        this.id = id;
        this.name = name;
        this.specialization = specialization;
        this.skill = skill;
        this.resilience = resilience;
        this.experience = experience;
        this.energy = energy;
        this.maxEnergy = maxEnergy;
        this.location = location;
        this.missionsCompleted = missionsCompleted;
        this.missionsWon = missionsWon;
        this.trainingSessions = trainingSessions;


        if (id >= idCounter) {
            idCounter = id + 1;
        }
    }

    public void train() {
        // Basic training logic: Gain XP, lose Energy
        if (this.energy >= 5) {
            this.experience += 10;
            this.energy -= 5;
        }
    }
    public int getEffectiveSkill() {
        return this.skill + this.experience;
    }

    public abstract int getSpecialBonus(String missionType);

    public abstract String getColor();

    public int act() {
        return getEffectiveSkill();
    }

    public CrewMember defend(int damage) {
        int effectiveDamage = Math.max(0, damage - this.resilience);
        this.energy = Math.max(0, this.energy - effectiveDamage);
        return this;
    }
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getSpecialization() {
        return specialization;
    }

    public int getSkill() {
        return skill;
    }

    public int getResilience() {
        return resilience;
    }

    public int getExperience() {
        return experience;
    }

    public int getEnergy() {
        return energy;
    }

    public int getMaxEnergy() {
        return maxEnergy;
    }

    public String getLocation() {
        return location;
    }

    public int getMissionsCompleted() {
        return missionsCompleted;
    }

    public int getMissionsWon() {
        return missionsWon;
    }

    public int getTrainingSessions() {
        return trainingSessions;
    }


    public void setName(String name) {
        this.name = name;
    }

    public void setSkill(int skill) {
        this.skill = skill;
    }

    public void setResilience(int resilience) {
        this.resilience = resilience;
    }

    public void setExperience(int experience) {
        this.experience = experience;
    }

    public void setEnergy(int energy) {
        // Basic Requirement: Energy shouldn't exceed max [cite: 71]
        if (energy > this.maxEnergy) {
            this.energy = this.maxEnergy;
        } else if (energy < 0) {
            this.energy = 0;
        } else {
            this.energy = energy;
        }
    }

    public void setMaxEnergy(int maxEnergy) {
        this.maxEnergy = maxEnergy;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public void setMissionsCompleted(int missionsCompleted) {
        this.missionsCompleted = missionsCompleted;
    }

    public void setMissionsWon(int missionsWon) {
        this.missionsWon = missionsWon;
    }

    public void setTrainingSessions(int trainingSessions) {
        this.trainingSessions = trainingSessions;
    }

    // Static getter for the ID counter [cite: 100]
    public static int getNumberOfCreated() {
        return idCounter;
    }
}