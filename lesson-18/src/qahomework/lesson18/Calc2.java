package qahomework.lesson18;

public class Calc2 extends Calc1 {
  public int sum(int... args) {
    int sum = 0;
    for (int i : args) {
      sum += i;
    }

    return sum;
  }
}
