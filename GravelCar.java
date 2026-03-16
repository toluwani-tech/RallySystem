package main;
public class GravelCar extends RallyCar {

    public GravelCar(String make, String model, int hp) {
        super(make, model, hp);
    }

    @Override
    public double calculatePerformance() {
        return horsepower * 1.35 + 50;
    }
}