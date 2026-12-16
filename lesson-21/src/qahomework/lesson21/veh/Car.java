package qahomework.lesson21.veh;

public class Car extends Vehicle implements Refuelable {
  private final int maxFuel;

  private final int fuelRate; // сколько жрет авто на 100 км

  private int fuel = 0;

  public Car(String brand, int maxFuel, int fuelRate) {
    super(brand);
    this.maxFuel = maxFuel;
    this.fuelRate = fuelRate;
  }

  @Override
  public void move() {
    System.out.println("Car " + getBrand() + " едет");
  }

  @Override
  public boolean canMove(int distance) {
    return distance >= 0 && distance / 100d * getFuelRate() <= getFuel();
  }

  @Override
  public int getFuelRate() {
    return fuelRate;
  }

  @Override
  public int getMaxFuel() {
    return maxFuel;
  }

  @Override
  public int getFuel() {
    return fuel;
  }

  @Override
  public void refuel(int fuel) {
    if (fuel < 1) {
      return;
    }

    System.out.println("Заправляем " + getBrand() + ": " + Math.min(getFuel() + fuel, getMaxFuel()));
    this.fuel = Math.min(getFuel() + fuel, getMaxFuel());
  }
}
