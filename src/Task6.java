import java.util.Scanner;

public class Task6 {
    public static void main(String[] args){
        Scanner scanner=new Scanner(System.in);

        System.out.println("Введите положительное целое число: ");
        String number = scanner.next();

        System.out.println("Первая цифра: " +number.charAt(0));
        scanner.close();
    }
}
