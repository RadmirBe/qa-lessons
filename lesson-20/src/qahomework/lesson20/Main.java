package qahomework.lesson20;

import qahomework.lesson20.veh.Car;
import qahomework.lesson20.veh.Truck;
import qahomework.lesson20.veh.Vehicle;

public class Main {
  static void main() {
    Vehicle vehicle = new Car("Mercedes");
    vehicle.move();

    vehicle = new Truck("Volvo");
    vehicle.move();
  }
}
