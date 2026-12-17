package qahomework.lesson23;

public class IntegerOverException extends Exception {
  private final int a, b;

  public IntegerOverException(int a, int b) {
    super("Результат вышел за пределы INT");
    this.a = a;
    this.b = b;
  }

  public int getA() {
    return a;
  }

  public int getB() {
    return b;
  }
}
