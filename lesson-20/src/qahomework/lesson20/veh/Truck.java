package qahomework.lesson20.veh;

public class Truck extends Vehicle {
  public Truck(String brand) {
    super(brand);
  }

  @Override
  public void move() {
    System.out.println("Truck " + getBrand() + " едет");
  }
}
