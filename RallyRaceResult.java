package main;
import java.util.LinkedHashMap;
import java.util.Map;

public class RallyRaceResult implements RaceResult {

    private String raceName;
    private Map<Driver, Integer> results = new LinkedHashMap<>();

    public RallyRaceResult(String raceName) {
        this.raceName = raceName;
    }

    @Override
    public void recordResult(Driver driver, int points) {
        results.put(driver, points);
        driver.addPoints(points);
    }

    @Override
    public void printResults() {
        System.out.println("Race: " + raceName);
        int pos = 1;
        for (Map.Entry<Driver, Integer> e : results.entrySet()) {
            System.out.println("Position " + pos + ": " +
                    e.getKey().getName() + " - " + e.getValue() + " points");
            pos++;
        }
        System.out.println();
    }
}