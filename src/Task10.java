import java.util.Random;
import java.util.Scanner;
/// Двузначный массив, разделённый на две строки
/// Если размер нечётный то в первой строке будет на один элемент больше

public class Task10 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.print("Размер массива: ");
        int size = scanner.nextInt();
        int[] numbers = new int[size];

        for (int i = 0; i < size; i++) {
            numbers[i] = random.nextInt(90) + 10;
        }

        int middle = (size + 1) / 2;

        for (int i = 0; i < middle; i++) {
            System.out.print(numbers[i] + " ");
        }
        System.out.println();

        for (int i = middle; i < size; i++) {
            System.out.print(numbers[i] + " ");
        }
        scanner.close();}
}