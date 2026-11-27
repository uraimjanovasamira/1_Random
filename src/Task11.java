import java.util.Random;
import java.util.Scanner;
/// Чётные и нечётные значения массива

public class Task11 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.print("Размер массива: ");
        int size = scanner.nextInt();
        int[] numbers = new int[size];

        for (int i = 0; i < size; i++) {
            numbers[i] = random.nextInt(90) + 10;
        }

        for (int number : numbers) {
            if (number % 2 == 0) {
                System.out.print(number + " ");}
        }
        System.out.println();

        for (int number : numbers) {
            if (number % 2 != 0) {
                System.out.print(number + " ");
            }
        }scanner.close();
    }
}