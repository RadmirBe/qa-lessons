package qahomework.lesson19;

import qahomework.lesson19.discount.TestClass;

public class Main {
  static void main() {
    var test = new TestClass.TestClass2(.1);

    System.out.println("Сумма со скидкой: " + test.getSumWithDiscount(100));
  }
}
