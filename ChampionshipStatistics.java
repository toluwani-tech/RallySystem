package main;

import java.util.Comparator;
import java.util.Map;
import java.util.stream.Collectors;

public class ChampionshipStatistics {

    public static double averagePoints(ChampionshipManager manager) {
        return manager.getDrivers().stream()
                .mapToInt(Driver::getTotalPoints)
                .average().orElse(0);
    }

    public static String mostSuccessfulCountry(ChampionshipManager manager) {
        Map<String, Integer> grouped = manager.getDrivers().stream()
                .collect(Collectors.groupingBy(
                        Driver::getCountry,
                        Collectors.summingInt(Driver::getTotalPoints)
                ));

        return grouped.entrySet().stream()
                .max(Comparator.comparingInt(Map.Entry::getValue))
                .map(Map.Entry::getKey)
                .orElse("None");
    }

    public static int totalChampionshipPoints(ChampionshipManager m) {
        return m.getDrivers().stream().mapToInt(Driver::getTotalPoints).sum();
    }
}