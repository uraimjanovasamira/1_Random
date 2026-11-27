import java.util.Random;

public class Methods12_30 {

    // 12. Есть ли элемент, больший или равный n
    static void task12(int[] numbers, int n) {
        for (int number : numbers) {
            if (number >= n) {
                System.out.println(true);
                return;
            }
        }
        System.out.println(false);
    }

    // 13. Количество true
    static void task13(boolean[] values) {
        int count = 0;
        for (boolean value : values) {
            if (value) count++;
        }
        System.out.println(count);
    }

    // 14. Вывести элементы больше 20
    static void task14(int[] numbers) {
        for (int number : numbers) {
            if (number > 20) System.out.print(number + " ");
        }
        System.out.println();
    }

    // 15. Сколько раз n встречается в массиве
    static void task15(int[] numbers, int n) {
        int count = 0;
        for (int number : numbers) {
            if (number == n) count++;
        }
        System.out.println(count);
    }

    // 16. Сумма цифр числа n
    static int task16(int n) {
        n = Math.abs(n);
        int sum = 0;
        while (n > 0) {
            sum += n % 10;
            n /= 10;
        }
        return sum;
    }

    // 17. Сумма элементов до индекса K включительно
    static int task17(int[] numbers, int k) {
        int sum = 0;
        for (int i = 0; i <= k && i < numbers.length; i++) {
            sum += numbers[i];
        }
        return sum;
    }

    // 18. Новый массив только с чётными элементами
    static int[] task18(int[] numbers) {
        int count = 0;
        for (int number : numbers) {
            if (number % 2 == 0) count++;
        }

        int[] evenNumbers = new int[count];
        int index = 0;
        for (int number : numbers) {
            if (number % 2 == 0) evenNumbers[index++] = number;
        }
        return evenNumbers;
    }

    // 19. День недели: 1 — понедельник, 7 — воскресенье
    static String task19(int day) {
        switch (day) {
            case 1: return "понедельник";
            case 2: return "вторник";
            case 3: return "среда";
            case 4: return "четверг";
            case 5: return "пятница";
            case 6: return "суббота";
            case 7: return "воскресенье";
            default: return "неверный номер дня";
        }
    }

    // 20. Заполнить массив положительными чётными двузначными числами
    static void task20(int[] numbers) {
        Random random = new Random();
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = (random.nextInt(45) + 5) * 2;
            System.out.print(numbers[i] + " ");
        }
        System.out.println();
    }

    // 21. Массив из n случайных букв нужного регистра
    static char[] task21(int n, boolean uppercase) {
        Random random = new Random();
        char[] letters = new char[n];
        char firstLetter = uppercase ? 'A' : 'a';

        for (int i = 0; i < n; i++) {
            letters[i] = (char) (firstLetter + random.nextInt(26));
        }
        return letters;
    }

    // 22. Первое найденное имя имеет чётный индекс
    static boolean task22(String[] names, String name) {
        for (int i = 0; i < names.length; i++) {
            if (names[i].equals(name)) return i % 2 == 0;
        }
        return false;
    }

    // 23. Случайный строго возрастающий массив
    static int[] task23(int n) {
        Random random = new Random();
        int[] numbers = new int[n];
        if (n == 0) return numbers;

        numbers[0] = random.nextInt(10);
        for (int i = 1; i < n; i++) {
            numbers[i] = numbers[i - 1] + random.nextInt(10) + 1;
        }
        return numbers;
    }

    // 24. Все ли числа положительные
    static boolean task24(int[] numbers) {
        for (int number : numbers) {
            if (number <= 0) return false;
        }
        return true;
    }

    // 25. Индексы двух элементов, сумма которых равна n; если нет — {-1}
    static int[] task25(int[] numbers, int n) {
        for (int i = 0; i < numbers.length; i++) {
            for (int j = i + 1; j < numbers.length; j++) {
                if (numbers[i] + numbers[j] == n) {
                    return new int[]{i, j};
                }
            }
        }
        return new int[]{-1};
    }

    // 26. Ровно пять элементов равны 2
    static boolean task26(int[] numbers) {
        int count = 0;
        for (int number : numbers) {
            if (number == 2) count++;
        }
        return count == 5;
    }

    // 27. Повторить слово n раз
    static String task27(String word, int n) {
        String result = "";
        for (int i = 0; i < n; i++) {
            result += word;
        }
        return result;
    }

    // 28. Есть ли подряд числа 1, 2, 3
    static boolean task28(int[] numbers) {
        for (int i = 0; i + 2 < numbers.length; i++) {
            if (numbers[i] == 1 && numbers[i + 1] == 2 && numbers[i + 2] == 3) {
                return true;
            }
        }
        return false;
    }

    // 29. Есть ли число 9 среди первых четырёх элементов
    static boolean task29(int[] numbers) {
        for (int i = 0; i < numbers.length && i < 4; i++) {
            if (numbers[i] == 9) return true;
        }
        return false;
    }

    // 30. Есть ли три одинаковых числа подряд
    static boolean task30(int[] numbers) {
        for (int i = 0; i + 2 < numbers.length; i++) {
            if (numbers[i] == numbers[i + 1] && numbers[i] == numbers[i + 2]) {
                return true;
            }
        }
        return false;
    }
}