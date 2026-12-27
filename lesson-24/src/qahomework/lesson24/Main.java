package qahomework.lesson24;

import java.util.ArrayList;
import java.util.List;

public class Main {
  private static final List<Purchase> purchases = new ArrayList<>();

  static void main() {
    final var milk = new Purchase(1, "Молоко");
    final var bread = new Purchase(2, "Хлеб");
    final var butter = new Purchase(3, "Масло");
    final var potato = new Purchase(4, "Картошка");

    purchases.add(milk);
    purchases.add(bread);
    purchases.add(butter);
    purchases.add(potato);

    purchases.add(bread);
    purchases.add(bread);

    System.out.println(purchases);
    removePurchase(bread);
    System.out.println(purchases);
  }

  static void removePurchase(Purchase purchase) {
    purchases.removeIf(p -> p.getId() == purchase.getId());
  }
}
