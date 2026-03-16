package main;

public class AsphaltCar extends RallyCar {

    public AsphaltCar(String make, String model, int horsepower) {
        super(make, model, horsepower);
    }

    @Override
    public double calculatePerformance() {
        // Example algorithm for asphalt
        return horsepower * 1.45 + 5;
    }
}