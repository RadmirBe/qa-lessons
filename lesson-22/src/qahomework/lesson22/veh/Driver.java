package qahomework.lesson22.veh;

public class Driver<T extends Vehicle> {
  private final String name;

  private final T vehicle;

  public Driver(String name, T vehicle) {
    this.name = name;
    this.vehicle = vehicle;
  }

  public String getName() {
    return name;
  }

  public T getVehicle() {
    return vehicle;
  }
}
