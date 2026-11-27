import java.util.Random;
/// Минимальное и максимальное из двадцати чисел от −50 до 50
public class Task2 {
    public static void main(String[] args) {
        Random random = new Random();

        int number = random.nextInt(101) - 50;
        int min = number;
        int max = number;

        System.out.println(number);

        for (int i = 2; i <= 20; i++) {
            number = random.nextInt(101) - 50;
            System.out.println(number);

            if (number < min) {
                min = number;
            }
            if (number > max) {
                max = number;
            }
        }

        System.out.println("Наименьшее число: " + min);
        System.out.println("Наибольшее число: " + max);
    }
}