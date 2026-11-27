import java.util.Scanner;
/// Продажа билетов

public class Task8 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Сколько билетов было в кассе? ");
        int tickets = scanner.nextInt();

        int soldTo = 0;
        int refused = 0;

        while (tickets > 0) {
            System.out.print("Сколько билетов хочет купить следующий покупатель? ");
            int wanted = scanner.nextInt();

            if (wanted > 0 && wanted <= tickets) {
                tickets -= wanted;
                soldTo++;
                System.out.println("Продажа выполнена. Осталось билетов: " + tickets);
            } else {
                refused++;
                System.out.println("Продать столько билетов нельзя. "
                        + "В наличии только " + tickets + " билета(ов).");
            }
        }
    }
}
