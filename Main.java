
import java.util.*;

public class Main {
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== ДЕМОНСТРАЦИЯ ВСЕХ ЗАДАНИЙ = ==\n");

        while (true) {
            System.out.println("\nВыберите задание для демонстрации:");
            System.out.println("1. Обобщенная коробка и сравнимое");
            System.out.println("2. Поиск максимума в коробках");
            System.out.println("3. Обобщенные методы (map, filter, reduce, collect)");
            System.out.println("4. Выход");
            System.out.print("Ваш выбор: ");

            int choice = readInt(1, 4);

            switch (choice) {
                case 1:
                    demoTask1();
                    break;
                case 2:
                    demoTask2();
                    break;
                case 3:
                    demoTask3();
                    break;
                case 4:
                    System.out.println("Выход из программы.");
                    scanner.close();
                    return;
            }
        }
    }

    private static void demoTask1() {
        System.out.println("\n=== ЗАДАНИЕ 1: ОБОБЩЕННАЯ КОРОБКА И СРАВНИМОЕ ===\n");

        // Демонстрация коробки с целыми числами
        System.out.println("1. Демонстрация Box<Integer>:");
        Box<Integer> intBox = new Box<>();
        System.out.println("Создана пустая коробка: " + intBox);

        try {
            System.out.print("Введите целое число для коробки: ");
            int num = readInt();
            intBox.setItem(num);
            System.out.println("После добавления: " + intBox);

            // Передаем коробку в метод
            processBox(intBox);

            System.out.println("После извлечения в методе: " + intBox);

        } catch (IllegalStateException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        // Демонстрация коробки со строками
        System.out.println("\n2. Демонстрация Box<String>:");
        Box<String> stringBox = new Box<>("Привет");
        System.out.println("Создана коробка: " + stringBox);

        try {
            stringBox.setItem("Новое значение");
        } catch (IllegalStateException e) {
            System.out.println("Ожидаемая ошибка: " + e.getMessage());
        }

        // Демонстрация IComparable
        System.out.println("\n3. Демонстрация IComparable:");
        System.out.print("Введите число для сравнения: ");
        int compareValue = readInt();
        IntComparable comparable = new IntComparable(compareValue);

        System.out.print("Введите число для сравнения с " + compareValue + ": ");
        int otherValue = readInt();
        int result = comparable.compare(otherValue);

        if (result < 0) {
            System.out.println(compareValue + " меньше " + otherValue);
        } else if (result > 0) {
            System.out.println(compareValue + " больше " + otherValue);
        } else {
            System.out.println(compareValue + " равно " + otherValue);
        }
    }

    private static void processBox(Box<Integer> box) {
        Integer value = box.getItem();
        System.out.println("В методе processBox извлечено значение: " + value);
    }

    // Main.java (часть demoTask2)
    private static void demoTask2() {
        System.out.println("\n=== ЗАДАНИЕ 2: ПОИСК МАКСИМУМА В КОРОБКАХ ===\n");

        List<Box<? extends Number>> boxes = new ArrayList<>();

        System.out.print("Сколько коробок с числами создать? (от 1 до 5): ");
        int count = readInt(1, 5);

        for (int i = 0; i < count; i++) {
            System.out.println("\nКоробка " + (i + 1) + ":");
            System.out.println("Выберите тип числа:");
            System.out.println("1. Integer");
            System.out.println("2. Double");
            System.out.println("3. Float");
            System.out.print("Ваш выбор: ");

            int typeChoice = readInt(1, 3);

            switch (typeChoice) {
                case 1:
                    System.out.print("Введите целое число: ");
                    int intValue = readInt();
                    boxes.add(new Box<>(intValue));
                    break;
                case 2:
                    System.out.print("Введите дробное число: ");
                    double doubleValue = readDouble();
                    boxes.add(new Box<>(doubleValue));
                    break;
                case 3:
                    System.out.print("Введите дробное число: ");
                    float floatValue = readFloat();
                    boxes.add(new Box<>(floatValue));
                    break;
            }
        }

        System.out.println("\nСозданные коробки:");
        for (int i = 0; i < boxes.size(); i++) {
            System.out.println("Коробка " + (i + 1) + ": " + boxes.get(i));
        }

        try {
            double max = MaxFinder.findMax(boxes);
            System.out.printf("\nМаксимальное значение в коробках: %.2f\n", max);

            // Показываем, что коробки теперь пусты
            System.out.println("\nПосле поиска максимума коробки опустели:");
            for (int i = 0; i < boxes.size(); i++) {
                System.out.println("Коробка " + (i + 1) + ": " + boxes.get(i));
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    private static void demoTask3() {
        System.out.println("\n=== ЗАДАНИЕ 3: ОБОБЩЕННЫЕ МЕТОДЫ ===\n");

        while (true) {
            System.out.println("\nВыберите подзадание:");
            System.out.println("1. Функция (map)");
            System.out.println("2. Фильтр (filter)");
            System.out.println("3. Сокращение (reduce)");
            System.out.println("4. Коллекционирование (collect)");
            System.out.println("5. Назад в главное меню");
            System.out.print("Ваш выбор: ");

            int choice = readInt(1, 5);

            switch (choice) {
                case 1:
                    demoMap();
                    break;
                case 2:
                    demoFilter();
                    break;
                case 3:
                    demoReduce();
                    break;
                case 4:
                    demoCollect();
                    break;
                case 5:
                    return;
            }
        }
    }

    private static void demoMap() {
        System.out.println("\n=== ФУНКЦИЯ (MAP) ===\n");

        // Пример 1: строки в их длины
        System.out.println("Пример 1: Преобразование строк в их длины");
        List<String> strings = Arrays.asList("qwerty", "asdfg", "zx");
        System.out.println("Исходный список: " + strings);

        List<Integer> lengths = GenericMethods.map(strings, String::length);
        System.out.println("Длины строк: " + lengths);

        // Пример 2: абсолютные значения чисел
        System.out.println("\nПример 2: Абсолютные значения чисел");
        List<Integer> numbers = Arrays.asList(1, -3, 7);
        System.out.println("Исходный список: " + numbers);

        List<Integer> absValues = GenericMethods.map(numbers, Math::abs);
        System.out.println("Абсолютные значения: " + absValues);

        // Пример 3: максимальные значения массивов
        System.out.println("\nПример 3: Максимальные значения массивов");
        List<int[]> arrays = Arrays.asList(
                new int[]{1, 2, 3},
                new int[]{-5, 0, 5},
                new int[]{10, 20, 30, 40}
        );

        System.out.print("Исходные массивы: ");
        for (int[] arr : arrays) {
            System.out.print(Arrays.toString(arr) + " ");
        }
        System.out.println();

        List<Integer> maxValues = GenericMethods.map(arrays, arr -> {
            int max = Integer.MIN_VALUE;
            for (int num : arr) {
                if (num > max) max = num;
            }
            return max;
        });

        System.out.println("Максимальные значения: " + maxValues);
    }

    private static void demoFilter() {
        System.out.println("\n=== ФИЛЬТР (FILTER) ===\n");

        // Пример 1: строки длиной >= 3
        System.out.println("Пример 1: Строки длиной не менее 3 символов");
        List<String> strings = Arrays.asList("qwerty", "asdfg", "zx");
        System.out.println("Исходный список: " + strings);

        List<String> filteredStrings = GenericMethods.filter(strings, s -> s.length() >= 3);
        System.out.println("После фильтрации: " + filteredStrings);

        // Пример 2: положительные числа
        System.out.println("\nПример 2: Положительные числа");
        List<Integer> numbers = Arrays.asList(1, -3, 7);
        System.out.println("Исходный список: " + numbers);

        List<Integer> positiveNumbers = GenericMethods.filter(numbers, n -> n > 0);
        System.out.println("Положительные числа: " + positiveNumbers);

        // Пример 3: массивы без положительных элементов
        System.out.println("\nПример 3: Массивы без положительных элементов");
        List<int[]> arrays = Arrays.asList(
                new int[]{-1, -2, -3},
                new int[]{-5, 0, 5},
                new int[]{-10, -20}
        );

        System.out.print("Исходные массивы: ");
        for (int[] arr : arrays) {
            System.out.print(Arrays.toString(arr) + " ");
        }
        System.out.println();

        List<int[]> negativeArrays = GenericMethods.filter(arrays, arr -> {
            for (int num : arr) {
                if (num > 0) return false;
            }
            return true;
        });

        System.out.print("Массивы без положительных элементов: ");
        for (int[] arr : negativeArrays) {
            System.out.print(Arrays.toString(arr) + " ");
        }
        System.out.println();
    }

    private static void demoReduce() {
        System.out.println("\n=== СОКРАЩЕНИЕ (REDUCE) ===\n");

        // Пример 1: конкатенация строк
        System.out.println("Пример 1: Конкатенация строк");
        List<String> strings = Arrays.asList("qwerty", "asdfg", "zx");
        System.out.println("Исходный список: " + strings);

        String concatenated = GenericMethods.reduce(strings, "", String::concat);
        System.out.println("Результат конкатенации: " + concatenated);

        // Пример 2: сумма чисел
        System.out.println("\nПример 2: Сумма чисел");
        List<Integer> numbers = Arrays.asList(1, -3, 7);
        System.out.println("Исходный список: " + numbers);

        Integer sum = GenericMethods.reduce(numbers, 0, Integer::sum);
        System.out.println("Сумма: " + sum);

        // Пример 3: общее количество элементов во всех списках
        System.out.println("\nПример 3: Общее количество элементов в списках списков");
        List<List<Integer>> listOfLists = Arrays.asList(
                Arrays.asList(1, 2, 3),
                Arrays.asList(4, 5),
                Arrays.asList(6, 7, 8, 9)
        );

        System.out.println("Исходный список: " + listOfLists);

        // Сначала преобразуем в список длин
        List<Integer> lengths = GenericMethods.map(listOfLists, List::size);
        System.out.println("Длины внутренних списков: " + lengths);

        // Затем суммируем
        Integer totalElements = GenericMethods.reduce(lengths, 0, Integer::sum);
        System.out.println("Общее количество элементов: " + totalElements);

        // Альтернативно, в одно действие
        Integer totalElements2 = GenericMethods.reduce(
                GenericMethods.map(listOfLists, List::size),
                0,
                Integer::sum
        );
        System.out.println("Общее количество элементов (в одно действие): " + totalElements2);

        // Демонстрация работы с пустым списком
        System.out.println("\nДемонстрация с пустым списком:");
        List<String> emptyList = new ArrayList<>();
        String result = GenericMethods.reduce(emptyList, "", String::concat);
        System.out.println("Результат для пустого списка: '" + result + "'");
    }

    private static void demoCollect() {
        System.out.println("\n=== КОЛЛЕКЦИОНИРОВАНИЕ (COLLECT) ===\n");

        // Пример 1: разделение чисел на положительные и отрицательные
        System.out.println("Пример 1: Разделение чисел на положительные и отрицательные");
        List<Integer> numbers = Arrays.asList(1, -3, 7, -2, 0, 5);
        System.out.println("Исходный список: " + numbers);

        Map<Boolean, List<Integer>> partitioned = GenericMethods.collect(
                numbers,
                () -> {
                    Map<Boolean, List<Integer>> map = new HashMap<>();
                    map.put(true, new ArrayList<>());
                    map.put(false, new ArrayList<>());
                    return map;
                },
                (map, num) -> {
                    if (num >= 0) {
                        map.get(true).add(num);
                    } else {
                        map.get(false).add(num);
                    }
                }
        );

        System.out.println("Положительные: " + partitioned.get(true));
        System.out.println("Отрицательные: " + partitioned.get(false));

        // Пример 2: группировка строк по длине
        System.out.println("\nПример 2: Группировка строк по длине");
        List<String> strings = Arrays.asList("qwerty", "asdfg", "zx", "qw", "abc", "test");
        System.out.println("Исходный список: " + strings);

        Map<Integer, List<String>> groupedByLength = GenericMethods.collect(
                strings,
                HashMap::new,
                (map, str) -> {
                    int length = str.length();
                    map.computeIfAbsent(length, k -> new ArrayList<>()).add(str);
                }
        );

        System.out.println("Строки, сгруппированные по длине:");
        for (Map.Entry<Integer, List<String>> entry : groupedByLength.entrySet()) {
            System.out.println("Длина " + entry.getKey() + ": " + entry.getValue());
        }

        // Пример 3: удаление дубликатов
        System.out.println("\nПример 3: Удаление дубликатов строк");
        List<String> stringsWithDuplicates = Arrays.asList("qwerty", "asdfg", "qwerty", "qw");
        System.out.println("Исходный список: " + stringsWithDuplicates);

        Set<String> uniqueStrings = GenericMethods.collect(
                stringsWithDuplicates,
                HashSet::new,
                Set::add
        );

        System.out.println("Уникальные строки: " + uniqueStrings);
    }

    private static int readInt() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Ошибка! Введите целое число: ");
            }
        }
    }

    private static int readInt(int min, int max) {
        while (true) {
            int value = readInt();
            if (value >= min && value <= max) {
                return value;
            }
            System.out.printf("Ошибка! Введите число от %d до %d: ", min, max);
        }
    }

    private static double readDouble() {
        while (true) {
            try {
                return Double.parseDouble(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Ошибка! Введите дробное число: ");
            }
        }
    }

    private static float readFloat() {
        while (true) {
            try {
                return Float.parseFloat(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Ошибка! Введите дробное число: ");
            }
        }
    }
}