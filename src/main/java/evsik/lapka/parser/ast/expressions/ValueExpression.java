package evsik.lapka.parser.ast.expressions;

import evsik.lapka.lib.values.BooleanValue;
import evsik.lapka.lib.values.NumberValue;
import evsik.lapka.lib.values.StringValue;
import evsik.lapka.lib.values.Value;

public class ValueExpression implements Expression {
    private final Value value;

    public ValueExpression(double value) {
        this.value = new NumberValue(value);
    }

    public ValueExpression(String value) {
        this.value = new StringValue(value);
    }

    public ValueExpression(boolean value) {
        this.value = new BooleanValue(value);
    }

    @Override
    public Value eval() {
        return value;
    }

    @Override
    public String toString() {
        return value.asString();
    }
}