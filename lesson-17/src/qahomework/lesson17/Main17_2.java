package qahomework.lesson17;

import java.util.Arrays;
import java.util.Random;

public class Main17_2 {
  static void main() {
    final var arr = createArray(10, 1, 100);
    System.out.println(Arrays.toString(arr));

    int sum = 0,
        min = arr[0],
        max = arr[0],
        avg = 0,
        odd = 0,
        even = 0;

    for (int i : arr) {
      sum += i;
      min = Math.min(min, i);
      max = Math.max(max, i);
      if (i % 2 == 0) {
        even++;
      } else {
        odd++;
      }
    }
    avg = sum / arr.length;

    System.out.println("Сумма: " + sum);
    System.out.println("Минимум: " + min);
    System.out.println("Максимум: " + max);
    System.out.println("Среднее: " + avg);
    System.out.println("Четных: " + even);
    System.out.println("Нечетных: " + odd);

    final var reverted = new int[arr.length];
    for (int i = arr.length; i > 0; i--) {
      reverted[arr.length - i] = arr[i - 1];
    }
    System.out.println("Перевернутый: " + Arrays.toString(reverted));

    Arrays.sort(arr);
    System.out.println("Сортированный: " + Arrays.toString(arr));
  }

  static int[] createArray(int length, int start, int end) {
    final Random random = new Random();

    final var array = new int[length];
    for (int i = 0; i < length; i++) {
      array[i] = random.nextInt(end - start + 1) + start;
    }

    return array;
  }
}
