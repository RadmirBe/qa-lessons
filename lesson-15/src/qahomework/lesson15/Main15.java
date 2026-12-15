package qahomework.lesson15;

public class Main15 {
  static void main() {
    task1();

    task2(10);

    task3(10);
  }

  static void task1() {
    int a = 1;
    double b = 2.134567d;
    float c = 3.31345f;
    byte d = 127;
    short e = 32_000;
    long f = 6_000_000_00L;
    boolean g = true;
    char h = 'a';

    System.out.println(a);
    System.out.println(b);
    System.out.println(c);
    System.out.println(d);
    System.out.println(e);
    System.out.println(f);
    System.out.println(g);
    System.out.println(h);
  }

  static final double PI = Math.PI;
  static void task2(double radius) {
    double result = PI * radius * radius;
    System.out.println("Площадь круга с радиусом " + radius + " = " + result);
  }

  static void task3(double kg) {
    final double PRICE_PER_KG = 250.50; // цена за кг
    final double DISCOUNT = 0.10; // скидка
    final int MIN_KG_FOR_DISCOUNT = 10; // 10кг нужно для получения скидки

    double price = PRICE_PER_KG * kg;
    if (kg >= MIN_KG_FOR_DISCOUNT) {
      price -= price * DISCOUNT;
    }

    System.out.println("Итого: " + price);
  }
}
