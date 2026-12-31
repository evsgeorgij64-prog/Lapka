package evsik.lapka.lib.values;

import java.util.Arrays;

public class ArrayValue implements Value {
    private final Value[] value;

    public ArrayValue(int size) {
        value = new Value[size];
    }

    public ArrayValue(Value[] value) {
        this.value = new Value[value.length];
        System.arraycopy(value, 0, this.value, 0, value.length);
    }

    public ArrayValue(ArrayValue array) {
        this(array.getValue());
    }

    public Value[] getValue() {
        return value;
    }

    public Value get(int index) {
        return value[index];
    }

    public void set(int index, Value value) {
        this.value[index] = value;
    }

    @Override
    public double asDouble() {
        throw new RuntimeException("Нельзя привести массив к числу");
    }

    @Override
    public boolean asBoolean() {
        return !Arrays.equals(value, new Value[0]);
    }

    @Override
    public String asString() {
        return Arrays.toString(value);
    }

    @Override
    public String toString() {
        return asString();
    }
}
