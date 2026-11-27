import java.util.Random;
/// Двадцать случайных чисел от 1 до 99
public class Task1 {
    public static void main(String[] args) {
        Random random = new Random();

        int divisor = random.nextInt(99) + 1;
        System.out.println("Первое число (делитель): " + divisor);

        for (int i = 2; i <= 20; i++) {
            int number = random.nextInt(99) + 1;
            System.out.println("Случайное число: " + number);

            if (number % divisor == 0) {
                System.out.println(number + " делится на " + divisor);
            }
        }
    }
}