package qahomework.lesson21.veh;

public class Truck extends Car {
  private int fuel1 = 0,
              fuel2 = 0;

  public Truck(String brand, int maxFuel, int fuelRate) {
    super(brand, maxFuel, fuelRate);
  }

  @Override
  public void move() {
    System.out.println("Truck " + getBrand() + " едет");
  }

  @Override
  public int getFuel() {
    return fuel1 + fuel2;
  }

  @Override
  public void refuel(int fuel) {
    if (fuel < 1) {
      return;
    }

    int add = Math.min(fuel, getMaxFuel() - fuel1);
    System.out.println("Заправляем " + getBrand() + " в первый бак: " + add);
    fuel1 += add;
    fuel -= add;

    if (fuel > 0) {
      System.out.println("Заправляем " + getBrand() + " во второй бак: " + Math.min(fuel, getMaxFuel()));
      fuel2 = Math.min(fuel2 + fuel, getMaxFuel());
    }
  }
}
