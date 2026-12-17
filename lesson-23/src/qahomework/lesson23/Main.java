package qahomework.lesson23;

public class Main {
  static void main() {
    final var calc = new Calc();

    try {
      System.out.println(calc.multiply(1_000_000, 3_000));
      System.out.println(calc.divide(10, 0));
      System.out.println(calc.sum("oOo1", "2"));
    } catch (ArithmeticException | IncorrectSumArgumentsException e) {
      System.out.println(e.getMessage());
    } catch (IntegerOverException e) {
      System.out.println(e.getMessage() + " (" + e.getA() + " * " + e.getB() + ")");
      throw new RuntimeException(e);
    } finally {
      System.out.println("Finally вызвался");
    }
  }
}
