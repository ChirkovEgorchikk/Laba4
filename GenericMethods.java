// Задание 3
import java.util.*;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class GenericMethods {

    public static <T, P> List<P> map(List<T> list, Function<T, P> function) {
        if (list == null || function == null) {
            throw new IllegalArgumentException("Список или функция null");
        }

        List<P> result = new ArrayList<>();
        for (T item : list) {
            result.add(function.apply(item));
        }
        return result;
    }

    public static <T> List<T> filter(List<T> list, Predicate<T> predicate) {
        if (list == null || predicate == null) {
            throw new IllegalArgumentException("Список или предикат null");
        }

        List<T> result = new ArrayList<>();
        for (T item : list) {
            if (predicate.test(item)) {
                result.add(item);
            }
        }
        return result;
    }

    public static <T> T reduce(List<T> list, BinaryOperator<T> operator) {
        return reduce(list, null, operator);
    }

    public static <T> T reduce(List<T> list, T identity, BinaryOperator<T> operator) {
        if (list == null || operator == null) {
            throw new IllegalArgumentException("Список или оператор null");
        }

        if (list.isEmpty()) {
            return identity;
        }

        Iterator<T> iterator = list.iterator();
        T result = identity != null ? identity : iterator.next();

        if (identity == null && !iterator.hasNext()) {
            return result;
        }

        if (identity == null) {
            result = iterator.next();
        }

        while (iterator.hasNext()) {
            result = operator.apply(result, iterator.next());
        }

        return result;
    }

    public static <T, P> P collect(
            List<T> list,
            Supplier<P> collectionFactory,
            java.util.function.BiConsumer<P, T> accumulator) {

        if (list == null || collectionFactory == null || accumulator == null) {
            throw new IllegalArgumentException("Один из параметров null");
        }

        P collection = collectionFactory.get();
        for (T item : list) {
            accumulator.accept(collection, item);
        }
        return collection;
    }
}