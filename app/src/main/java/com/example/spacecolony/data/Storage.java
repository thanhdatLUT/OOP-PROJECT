package com.example.spacecolony.data;

import com.example.spacecolony.models.CrewMember;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
public class Storage {
    // --- Singleton ---
    private static Storage instance;

    public static Storage getInstance() {
        if (instance == null) instance = new Storage("Colony Alpha");
        return instance;
    }

    /** Used by DataManager to replace the instance after loading saved data. */
    public static void setInstance(Storage storage) {
        instance = storage;
    }

    // --- Fields ---
    private String name;
    private final HashMap<Integer, CrewMember> crewMap;
    private int completedMissions; // used for threat scaling

    // --- Constructor ---
    public Storage(String name) {
        this.name             = name;
        this.crewMap          = new HashMap<>();
        this.completedMissions = 0;
    }

    // --- Crew management ---
    public void addCrewMember(CrewMember cm) {
        crewMap.put(cm.getId(), cm);
    }

    public CrewMember getCrewMember(int id) {
        return crewMap.get(id);
    }

    public void removeCrewMember(int id) {
        crewMap.remove(id);
    }

    /** Returns all crew members regardless of location. */
    public List<CrewMember> getAllCrew() {
        return new ArrayList<>(crewMap.values());
    }

    /** Returns crew members at a specific location. */
    public List<CrewMember> getCrewAt(String location) {
        List<CrewMember> result = new ArrayList<>();
        for (CrewMember cm : crewMap.values()) {
            if (cm.getLocation().equals(location)) result.add(cm);
        }
        return result;
    }

    public List<CrewMember> getCrewInQuarters() {
        return getCrewAt("Quarters");
    }

    public List<CrewMember> getCrewInSimulator() {
        return getCrewAt("Simulator");
    }

    public List<CrewMember> getCrewInMissionControl() {
        return getCrewAt("Mission Control");
    }

    public List<CrewMember> getCrewInMedbay() {
        return getCrewAt("Medbay");
    }

    // --- Mission counter ---

    public int getCompletedMissions() {
        return completedMissions;
    }
    public void incrementCompletedMissions() {
        completedMissions++;
    }
    public void setCompletedMissions(int n) {
        completedMissions = n;
    }

    // --- Colony name ---

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    // --- Raw map access ---

    public Map<Integer, CrewMember> getCrewMap() {
        return crewMap;
    }

    // --- Summary helpers for the home screen ---

    public int countAt(String location) {
        return getCrewAt(location).size();
    }

    public int totalCrew() {
        return crewMap.size();
    }
}


