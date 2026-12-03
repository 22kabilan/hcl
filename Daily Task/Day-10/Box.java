public class Box<T extends Number> {
    private final T value;

    public Box(T value) {
        this.value = value;
    }

    public T get() {
        return value;
    }

    public double doubleValue() {
        return value.doubleValue();
    }

    public boolean isGreaterThan(Box<? extends Number> other) {
        return this.doubleValue() > other.doubleValue();
    }

    @Override
    public String toString() {
        return "Box[" + value + "]";
    }
}
