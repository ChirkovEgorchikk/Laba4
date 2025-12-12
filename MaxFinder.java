// Задание 2.2
import java.util.List;

public class MaxFinder {
    public static double findMax(List<Box<? extends Number>> boxes) {
        if (boxes == null || boxes.isEmpty()) {
            throw new IllegalArgumentException("Список коробок пуст или null");
        }

        double max = Double.NEGATIVE_INFINITY;
        for (Box<? extends Number> box : boxes) {
            if (box.isFull()) {
                // Временное сохранение значения для вычисления
                Number num = box.getItem();
                // Не возвращаем значение обратно в коробку
                // Просто используем его для вычисления максимума
                double value = num.doubleValue();
                if (value > max) {
                    max = value;
                }
            }
        }

        if (max == Double.NEGATIVE_INFINITY) {
            throw new IllegalArgumentException("Все коробки пусты");
        }

        return max;
    }
}