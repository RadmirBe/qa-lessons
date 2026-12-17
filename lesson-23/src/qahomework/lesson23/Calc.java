package qahomework.lesson23;

public class Calc {
  public double divide(int a, int b) throws ArithmeticException {
    if (b == 0) {
      throw new ArithmeticException("Деление на 0!");
    }

    return a / (double) b;
  }

  public int multiply(int a, int b) throws IntegerOverException {
    if ((long) a * b > Integer.MAX_VALUE || (long) a * b < Integer.MIN_VALUE) {
      throw new IntegerOverException(a, b);
    }

    return a * b;
  }

  public int sum(String a, String b) throws IncorrectSumArgumentsException {
    final int intA;
    try {
      intA = Integer.parseInt(a);
    } catch (NumberFormatException e) {
      throw new IncorrectSumArgumentsException(a, b);
    }

    final int intB;
    try {
      intB = Integer.parseInt(b);
    } catch (NumberFormatException e) {
      throw new IncorrectSumArgumentsException(a, b);
    }

    return intA + intB;
  }
}
