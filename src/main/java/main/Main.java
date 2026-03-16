package main;

public class Main {

    public static void main(String[] args) {

        ChampionshipManager manager = ChampionshipManager.getInstance();

        GravelCar gravelCar = new GravelCar("Toyota", "GR Yaris", 380);
        AsphaltCar asphaltCar = new AsphaltCar("Hyundai", "i20", 390);

        Driver ogier = new Driver("Sebastien Ogier", "France", gravelCar);
        Driver rovanpera = new Driver("Kalle Rovanpera", "Finland", gravelCar);
        Driver tanak = new Driver("Ott Tanak", "Estonia", asphaltCar);
        Driver neuville = new Driver("Thierry Neuville", "Belgium", asphaltCar);

        manager.registerDriver(ogier);
        manager.registerDriver(rovanpera);
        manager.registerDriver(tanak);
        manager.registerDriver(neuville);

        RallyRaceResult race1 = new RallyRaceResult("Rally Finland", "Jyväskylä");
        race1.recordResult(ogier, 1, 25);
        race1.recordResult(tanak, 2, 18);
        race1.recordResult(rovanpera, 3, 15);
        race1.recordResult(neuville, 4, 12);
        manager.addRace(race1);

        RallyRaceResult race2 = new RallyRaceResult("Monte Carlo Rally", "Monaco");
        race2.recordResult(rovanpera, 1, 25);
        race2.recordResult(neuville, 2, 18);
        race2.recordResult(ogier, 3, 15);
        race2.recordResult(tanak, 4, 12);
        manager.addRace(race2);

        System.out.println("===== CHAMPIONSHIP STANDINGS =====");
        for (Driver d : manager.getStandingsDescending()) {
            System.out.println(d.getName() + " (" + d.getCountry() + "): " + d.getTotalPoints() + " points");
        }

        Driver leader = manager.getLeadingDriver();
        if (leader != null) {
            System.out.println("\n===== CHAMPIONSHIP LEADER =====");
            System.out.println(leader.getName() + " with " + leader.getTotalPoints() + " points");
        }

        System.out.println("\n===== CHAMPIONSHIP STATISTICS =====");
        System.out.println("Total Drivers: " + ChampionshipManager.getTotalDriversRegistered());
        System.out.println("Total Races: " + ChampionshipManager.getTotalRacesHeld());
        System.out.printf("Average Points Per Driver: %.2f%n",
                ChampionshipStatistics.averagePointsPerDriver(manager.getDrivers()));
        System.out.println("Most Successful Country: " +
                ChampionshipStatistics.mostSuccessfulCountry(manager.getDrivers()));
        System.out.println("Total Championship Points: " +
                ChampionshipStatistics.totalChampionshipPoints(manager.getDrivers()));

        System.out.println("\n===== CAR PERFORMANCE RATINGS =====");
        System.out.println("Gravel Car Performance: " + gravelCar.calculatePerformance());
        System.out.println("Asphalt Car Performance: " + asphaltCar.calculatePerformance());
    }
}