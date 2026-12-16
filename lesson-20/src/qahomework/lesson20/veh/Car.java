package qahomework.lesson20.veh;

public class Car extends Vehicle {
  public Car(String brand) {
    super(brand);
  }

  @Override
  public void move() {
    System.out.println("Car " + getBrand() + " едет");
  }
}
