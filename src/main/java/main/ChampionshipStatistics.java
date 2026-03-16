package main;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ChampionshipStatistics {

    public static double averagePointsPerDriver(List<Driver> drivers) {
        if (drivers == null || drivers.isEmpty()) return 0.0;
        int total = 0;
        for (Driver d : drivers) total += d.getTotalPoints();
        return (double) total / drivers.size();
    }

    public static String mostSuccessfulCountry(List<Driver> drivers) {
        if (drivers == null || drivers.isEmpty()) return "N/A";
        Map<String, Integer> countryPoints = new HashMap<>();
        for (Driver d : drivers) {
            countryPoints.put(d.getCountry(),
                    countryPoints.getOrDefault(d.getCountry(), 0) + d.getTotalPoints());
        }
        String best = "N/A";
        int bestScore = -1;
        for (Map.Entry<String, Integer> e : countryPoints.entrySet()) {
            if (e.getValue() > bestScore) {
                bestScore = e.getValue();
                best = e.getKey();
            }
        }
        return best;
    }

    public static int totalChampionshipPoints(List<Driver> drivers) {
        int total = 0;
        if (drivers == null) return 0;
        for (Driver d : drivers) total += d.getTotalPoints();
        return total;
    }
}