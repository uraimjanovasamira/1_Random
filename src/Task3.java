import java.util.Scanner;
/// Вычитать введённые числа из X, пока X не станет нулём или отрицательным
public class Task3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите положительное целое X: ");
        int x = scanner.nextInt();

        while (x > 0) {
            System.out.print("Введите число для вычитания: ");
            int number = scanner.nextInt();
            x -= number;
            System.out.println("Текущее X: " + x);
        }

        System.out.println("X стало нулём или отрицательным.");
        scanner.close();
    }
}