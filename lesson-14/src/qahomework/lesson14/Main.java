package qahomework.lesson14;

public class Main {
  static void main(String[] args) {
    task1(7);

    task2(15, 23);

    task3(-5);

    task4(2024);
  }

  static void task1(int number) {
    System.out.println((number % 2 == 0) ? "Чётное" : "Не чётное");
  }

  static void task2(int a, int b) {
    System.out.println("Максимальное: " + Math.max(a, b));
  }

  static void task3(int number) {
    System.out.println("Число " + number + ": " + (number >= 0 ? "положительное" : "отрицательное"));
  }

  static void task4(int year) {
    boolean result = year % 400 == 0 || (year % 4 == 0 && year % 100 != 0);
    System.out.println("Год " + year + ": " + (result ? "високосный" : "не високосный"));
  }
}
