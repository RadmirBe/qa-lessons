package qahomework.lesson22;

import qahomework.lesson22.veh.Car;
import qahomework.lesson22.veh.Driver;
import qahomework.lesson22.veh.Truck;

public class Main {
  static void main() {
    var car = new Car("Mercedes", 100, 7);
    var truck = new Truck("Volvo", 500, 15);

    var driverIvan = new Driver<>("Иван", car);
    var driverSasha = new Driver<>("Саша", truck);

    System.out.println(driverIvan.getVehicle());
    System.out.println(driverSasha.getVehicle());
  }
}
