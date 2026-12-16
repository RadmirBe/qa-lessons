package qahomework.lesson19.discount;

public class TestClass {
  private final double discount;

  private TestClass(double discount) {
    this.discount = discount;
  }

  protected double getDiscount() {
    return discount;
  }

  public static class TestClass2 extends TestClass {
    public TestClass2(double discount) {
      super(discount < 0 ? 0 : discount > 1 ? 1 : discount);
    }

    public double getSumWithDiscount(int sum) {
      return sum - sum * getDiscount();
    }
  }
}
