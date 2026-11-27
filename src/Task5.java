import java.util.Scanner;
/// Вывести чётные и нечётные числа

public class Task5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите целое число: ");
        String number = scanner.nextLine();

        System.out.println("Чётные цифры:");
        for (int i = 0; i < number.length(); i++) {
            char digit = number.charAt(i);

            if (Character.isDigit(digit) && (digit - '0') % 2 == 0) {
                System.out.print(digit + " ");
            }
        }
        System.out.println();
        System.out.println("Нечётные цифры:");
        for (int i = 0; i < number.length(); i++) {
            char digit = number.charAt(i);

            if (Character.isDigit(digit) && (digit - '0') % 2 != 0) {
                System.out.print(digit + " ");
            }
        }
        scanner.close();
    }
}