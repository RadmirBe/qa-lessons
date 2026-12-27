package qahomework.lesson25;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;

public class Main {
  static void main() {
    task1();
    task2();
  }

  static void task1() {
    final var list = new ArrayList<>(List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10));
    final var iterator = list.iterator();
    while (iterator.hasNext()) {
      final var item = iterator.next();
      if (item % 2 == 0) {
        iterator.remove();
      }
    }

    System.out.println(list);
  }

  static void task2() {
    final var list = new ArrayList<List<String>>();

    list.add(List.of(
        "Хлеб",
        "Молоко",
        "Картошка",
        "Огурцы"
    ));

    list.add(List.of(
        "Морковь",
        "Молоко",
        "Лук",
        "Сметана"
    ));

    list.add(List.of(
        "Морковь",
        "Конфеты",
        "Мороженное",
        "Мясо"
    ));

    final var result = list.stream()
        .flatMap(Collection::stream)
        .distinct()
        .sorted(Comparator.comparing(String::length))
        .toList();

    System.out.println(result);
  }
}
