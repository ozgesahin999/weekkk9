package main;

public class GravelCar extends RallyCar {

    public GravelCar(String make, String model, int horsepower) {
        super(make, model, horsepower);
    }

    @Override
    public double calculatePerformance() {
        // Example algorithm for gravel
        return horsepower * 1.3 + 10;
    }
}