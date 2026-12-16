package qahomework.lesson20.veh;

public class Vehicle {
  private final String brand;

  protected Vehicle(String brand) {
    this.brand = brand;
  }

  public String getBrand() {
    return brand;
  }

  public void move() {
    System.out.println("Vehicle " + getBrand() + " едет");
  }
}
