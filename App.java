
package main;

public class App {

    public static void main(String[] args) {

        ChampionshipManager manager = ChampionshipManager.getInstance();

        // Create cars
        RallyCar gravelCar = new GravelCar("Toyota", "Yaris", 315);
        RallyCar asphaltCar = new AsphaltCar("Hyundai", "i20", 300);

        // Register drivers
        Driver ogier = new Driver("Toluwani Bamiro", "Nigeria", gravelCar);
        Driver rovanpera = new Driver("Lois Agbonlaho", "Finland", asphaltCar);
        Driver tanak = new Driver("Ott Tänak", "Estonia", gravelCar);
        Driver neuville = new Driver("Thierry Neuville", "Belgium", asphaltCar);

        manager.registerDriver(ogier);
        manager.registerDriver(rovanpera);
        manager.registerDriver(tanak);
        manager.registerDriver(neuville);

        // ----- RACE 1 -----
        RallyRaceResult finland = new RallyRaceResult("Rally Finland");
        finland.recordResult(ogier, 25);
        finland.recordResult(tanak, 18);
        finland.recordResult(rovanpera, 15);
        finland.recordResult(neuville, 12);
        manager.addRace(finland);

        // Switch cars
        ogier.setCar(asphaltCar);

        // ----- RACE 2 -----
        RallyRaceResult monte = new RallyRaceResult("Monte Carlo Rally");
        monte.recordResult(rovanpera, 25);
        monte.recordResult(neuville, 18);
        monte.recordResult(ogier, 15);
        monte.recordResult(tanak, 12);
        manager.addRace(monte);

        // PRINT STANDINGS
        System.out.println("===== CHAMPIONSHIP STANDINGS =====");
        manager.getDrivers().stream()
                .sorted((a, b) -> b.getTotalPoints() - a.getTotalPoints())
                .forEach(d -> System.out.println(d.getName() + " (" +
                        d.getCountry() + "): " + d.getTotalPoints() + " points"));

        System.out.println("\n===== LEADER =====");
        System.out.println(manager.getLeader().getName());

        System.out.println("\n===== STATISTICS =====");
        System.out.println("Average Points: " + ChampionshipStatistics.averagePoints(manager));
        System.out.println("Most Successful Country: " +
                ChampionshipStatistics.mostSuccessfulCountry(manager));
        System.out.println("Total Championship Points: " +
                ChampionshipStatistics.totalChampionshipPoints(manager));

        System.out.println("\n===== RACE RESULTS =====");
        manager.getRaces().forEach(RallyRaceResult::printResults);

        System.out.println("===== CAR PERFORMANCE =====");
        System.out.println("Gravel Car: " + gravelCar.calculatePerformance());
        System.out.println("Asphalt Car: " + asphaltCar.calculatePerformance());
    }
}