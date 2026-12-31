package evsik.lapka.parser.ast.expressions;

import evsik.lapka.lib.Variables;
import evsik.lapka.lib.values.Value;

public class VariableExpression implements Expression {
    private final String name;
    private Value lastValue;

    public VariableExpression(String name) {
        this.name = name;
    }

    @Override
    public Value eval() {
        if (!Variables.isExists(name)) throw new RuntimeException("Неизвестная переменная '" + name + "'");

        lastValue = Variables.get(name);
        return lastValue;
    }

    @Override
    public String toString() {
        return name + "[" + lastValue + "]";
    }
}