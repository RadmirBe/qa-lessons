package qahomework.lesson23;

public class IncorrectSumArgumentsException extends Exception {
  private final String a, b;

  public IncorrectSumArgumentsException(String a, String b) {
    super("Неправильно указано число при сложении (" + a + " + " + b + ")");
    this.a = a;
    this.b = b;
  }

  public String getA() {
    return a;
  }

  public String getB() {
    return b;
  }
}
