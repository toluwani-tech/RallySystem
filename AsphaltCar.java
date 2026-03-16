package main;
public class AsphaltCar extends RallyCar {

    public AsphaltCar(String make, String model, int hp) {
        super(make, model, hp);
    }

    @Override
    public double calculatePerformance() {
        return horsepower * 1.55 + 70;
    }
}