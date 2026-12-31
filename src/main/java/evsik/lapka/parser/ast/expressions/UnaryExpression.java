package evsik.lapka.parser.ast.expressions;

import evsik.lapka.lib.values.NumberValue;
import evsik.lapka.lib.values.Value;

public class UnaryExpression implements Expression {
    private final Expression expr;
    private final char operation;

    public UnaryExpression(char operation, Expression expr) {
        this.expr = expr;
        this.operation = operation;
    }

    @Override
    public Value eval() {
        Value eval = expr.eval();
        return switch (operation) {
            case '-' -> new NumberValue(-eval.asDouble());
            case '+' -> new NumberValue(eval.asDouble());
            default -> throw new RuntimeException("Неизвестный унарный оператор '" + operation + "'");
        };
    }

    @Override
    public String toString() {
        return operation + expr.toString();
    }
}