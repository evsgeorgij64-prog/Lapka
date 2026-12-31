package evsik.lapka.lib.values;

public class StringValue implements Value {
    private final String value;

    public StringValue(String value) {
        this.value = value;
    }

    @Override
    public double asDouble() {
        try {
            return Double.parseDouble(value);
        }
        catch (NumberFormatException e) {
            throw new RuntimeException("Строка '" + value + "' не может быть числом");
        }
    }

    @Override
    public String asString() {
        return value;
    }

    @Override
    public boolean asBoolean() {
        return !value.isEmpty();
    }

    @Override
    public String toString() {
        return asString();
    }
}
