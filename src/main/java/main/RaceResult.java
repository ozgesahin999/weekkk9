package main;

import java.util.Map;

public interface RaceResult {

    /**
     * Record the result for a driver.
     * @param driver driver
     * @param position finishing position (1 = first)
     * @param points points awarded
     */
    void recordResult(Driver driver, int position, int points);

    /**
     * Get map of results: driver -> points (or finishing points).
     */
    Map<Driver, Integer> getResults();
}