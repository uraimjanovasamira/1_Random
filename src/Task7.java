import java.util.Scanner;
/// Число с обратным порядком цифр

public class Task7 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите целое число: ");
        String number = scanner.next();

        boolean negative = number.startsWith("-");
        int start = negative ? 1 : 0;

        for (int i = number.length() - 1; i >= start; i--){
            System.out.println(number.charAt(i));
        }
        if (negative){
            System.out.println("-");
        }
        System.out.println();
        scanner.close();
    }
}
