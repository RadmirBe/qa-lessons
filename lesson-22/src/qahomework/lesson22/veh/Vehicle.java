package qahomework.lesson22.veh;

public abstract class Vehicle {
  private final String brand;

  private final VehicleColor color;

  protected Vehicle(String brand) {
    this(brand, VehicleColor.RED);
  }

  protected Vehicle(String brand, VehicleColor color) {
    this.brand = brand;
    this.color = color;
  }

  public String getBrand() {
    return brand;
  }

  public VehicleColor getColor() {
    return color;
  }

  public void move() {
    System.out.println("Vehicle " + getBrand() + " едет");
  }

  public abstract boolean canMove(int distance);
}
