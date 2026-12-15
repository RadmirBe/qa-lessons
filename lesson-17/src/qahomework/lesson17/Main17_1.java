package qahomework.lesson17;

public class Main17_1 {
  static void main() {
    System.out.println("Первое число: " + getFirstNumber(10));
  }

  static int getFirstNumber(int start) {
    while (true) {
      if (start % 2 != 0 && start % 7 == 0) {
        return start;
      }

      start++;
    }
  }
}
