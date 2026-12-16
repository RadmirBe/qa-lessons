package qahomework.lesson21.veh;

public interface Refuelable {
  int getMaxFuel();

  int getFuelRate();

  int getFuel();

  void refuel(int fuel);
}
