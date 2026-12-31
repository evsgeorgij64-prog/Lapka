package evsik.lapka.parser.ast.expressions;

import evsik.lapka.lib.values.BooleanValue;
import evsik.lapka.lib.values.NumberValue;
import evsik.lapka.lib.values.StringValue;
import evsik.lapka.lib.values.Value;

public class ConditionExpression implements Expression {
    private final Expression expr1, expr2;
    private final String operation;

    public ConditionExpression(String operation, Expression expr1, Expression expr2) {
        this.expr1 = expr1;
        this.expr2 = expr2;
        this.operation = operation;
    }

    @Override
    public Value eval() {
        final Value value1V = expr1.eval();
        final Value value2V = expr2.eval();

        if (operation.equals("&&") || operation.equals("||")) {
            boolean value1 = isTruthy(value1V);
            boolean value2 = isTruthy(value2V);
            return switch (operation) {
                case "&&" -> new BooleanValue(value1 && value2);
                case "||" -> new BooleanValue(value1 || value2);
                default -> throw new RuntimeException("Неизвестный оператор '" + operation + "'");
            };
        }

        if (value1V instanceof NumberValue && value2V instanceof NumberValue) {
            double value1 = value1V.asDouble();
            double value2 = value2V.asDouble();
            return switch (operation) {
                case "==" -> new BooleanValue(value1 == value2);
                case "!=" -> new BooleanValue(value1 != value2);
                case "<" -> new BooleanValue(value1 < value2);
                case ">" -> new BooleanValue(value1 > value2);
                case "<=" -> new BooleanValue(value1 <= value2);
                case ">=" -> new BooleanValue(value1 >= value2);
                default -> throw new RuntimeException("Неизвестный оператор '" + operation + "'");
            };
        }

        if (value1V instanceof StringValue && value2V instanceof StringValue) {
            String value1 = value1V.asString();
            String value2 = value2V.asString();
            return switch (operation) {
                case "==" -> new BooleanValue(value1.equals(value2));
                case "!=" -> new BooleanValue(!value1.equals(value2));
                case "<" -> new BooleanValue(value1.compareTo(value2) < 0);
                case ">" -> new BooleanValue(value1.compareTo(value2) > 0);
                case "<=" -> new BooleanValue(value1.compareTo(value2) <= 0);
                case ">=" -> new BooleanValue(value1.compareTo(value2) >= 0);
                default -> throw new RuntimeException("Неизвестный оператор '" + operation + "'");
            };
        }

        if (value1V instanceof BooleanValue && value2V instanceof BooleanValue) {
            boolean value1 = value1V.asBoolean();
            boolean value2 = value2V.asBoolean();
            return switch (operation) {
                case "==" -> new BooleanValue(value1 == value2);
                case "!=" -> new BooleanValue(value1 != value2);
                default -> throw new RuntimeException("Неизвестный оператор '" + operation + "'");
            };
        }

        throw new RuntimeException("Неизвестный тип значения - " + value1V.getClass() + ", " + value2V.getClass());
    }

    private boolean isTruthy(Value value) {
        return value.asBoolean();
    }

    @Override
    public String toString() {
        return "(" + expr1 + " " + operation + " " + expr2 + ")";
    }
}