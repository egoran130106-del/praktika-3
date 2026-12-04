// Практика 3, часть 2
import java.util.Random;

public class SelectionSortTiming {
    public static void main(String[] args) {
        int[] numbers = new int[100000];
        Random random = new Random();
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = random.nextInt(1000000);
        }

        StopWatch watch = new StopWatch();
        watch.start();
        for (int i = 0; i < numbers.length - 1; i++) {
            int min = i;
            for (int j = i + 1; j < numbers.length; j++) {
                if (numbers[j] < numbers[min]) {
                    min = j;
                }
            }
            int temp = numbers[i];
            numbers[i] = numbers[min];
            numbers[min] = temp;
        }
        watch.stop();
        System.out.println("Время сортировки: " + watch.getElapsedTime() + " мс");
    }
}
