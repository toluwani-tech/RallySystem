package main;

import java.util.ArrayList;
import java.util.List;

public class ChampionshipManager {

    private static ChampionshipManager instance;

    private List<Driver> drivers = new ArrayList<>();
    private List<RallyRaceResult> races = new ArrayList<>();

    private ChampionshipManager() {}

    public static ChampionshipManager getInstance() {
        if (instance == null)
            instance = new ChampionshipManager();
        return instance;
    }

    public void registerDriver(Driver driver) {
        drivers.add(driver);
    }

    public void addRace(RallyRaceResult result) {
        races.add(result);
    }

    public List<Driver> getDrivers() { return drivers; }
    public List<RallyRaceResult> getRaces() { return races; }

    public Driver getLeader() {
        return drivers.stream()
                .max((a, b) -> a.getTotalPoints() - b.getTotalPoints())
                .orElse(null);
    }
}