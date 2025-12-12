//Задание 1.3
public class IntComparable implements IComparable<Integer> {
    private int value;

    public IntComparable(int value) {
        this.value = value;
    }

    @Override
    public int compare(Integer obj) {
        return Integer.compare(this.value, obj);
    }
}