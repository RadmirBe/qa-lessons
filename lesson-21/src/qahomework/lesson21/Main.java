package qahomework.lesson21;

import qahomework.lesson21.veh.Car;
import qahomework.lesson21.veh.Truck;
import qahomework.lesson21.veh.Vehicle;

public class Main {
  static void main() {
    var car = new Car("Mercedes", 100, 7);
    car.refuel(70);
    moveVehicle(car, 900);

    var truck = new Truck("Volvo", 500, 15);
    truck.refuel(600);
    moveVehicle(truck, 4_000);
  }

  private static void moveVehicle(Vehicle vehicle, int distance) {
    if (vehicle.canMove(distance)) {
      vehicle.move();
    } else {
      System.out.println("У транспорта " + vehicle.getBrand() + " недостаточно топлива");
    }
  }
}
