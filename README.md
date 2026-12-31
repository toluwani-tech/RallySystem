# Rally System

A small Java program that runs a rally championship: drivers, cars, race results, standings and statistics. I made it to practise object-oriented programming.

## What it does

- Registers drivers, who can switch cars between races
- Records points for each race and works out the standings
- Shows the leader, the average points and the most successful country

## What it practises

- **Inheritance and polymorphism:** `GravelCar` and `AsphaltCar` extend `RallyCar`, and each calculates its performance differently
- **Singleton:** one `ChampionshipManager` for the whole program
- **Collections and streams** for sorting and statistics

## Run it

```bash
javac -d out *.java
java -cp out main.App
```
