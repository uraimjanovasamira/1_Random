import java.util.Scanner;
/// Вводить пары чисел до первой одинаковой пары
///
public class Task4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int sumFirst = 0;
        int sumSecond = 0;

        while (true) {
            System.out.print("Введите первое число: ");
            int first = scanner.nextInt();

            System.out.print("Введите второе число: ");
            int second = scanner.nextInt();

            if (first == second) {
                break;
            }

            sumFirst += first;
            sumSecond += second;
        }

        System.out.println("Сумма первых чисел: " + sumFirst);
        System.out.println("Сумма вторых чисел: " + sumSecond);

        scanner.close();
    }
}