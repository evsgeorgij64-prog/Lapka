package evsik.lapka.lib.values;

public class BooleanValue implements Value {
    private final boolean value;

    public BooleanValue(boolean value) {
        this.value = value;
    }

    @Override
    public double asDouble() {
        if (!value)
            return 0;
        return 1;
    }

    @Override
    public boolean asBoolean() {
        return value;
    }

    @Override
    public String asString() {
        if (!value)
            return "Ложь";
        return "Истина";
    }

    @Override
    public String toString() {
        return asString();
    }
}