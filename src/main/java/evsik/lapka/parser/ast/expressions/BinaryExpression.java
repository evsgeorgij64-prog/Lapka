package evsik.lapka.parser.ast.expressions;

import evsik.lapka.Main;
import evsik.lapka.lib.LibFunctions;
import evsik.lapka.lib.Variables;
import evsik.lapka.lib.values.ArrayValue;
import evsik.lapka.lib.values.NumberValue;
import evsik.lapka.lib.values.StringValue;
import evsik.lapka.lib.values.Value;

public class BinaryExpression implements Expression {
    private final Expression expr1, expr2;
    private final char operation;

    public BinaryExpression(char operation, Expression expr1, Expression expr2) {
        this.expr1 = expr1;
        this.expr2 = expr2;
        this.operation = operation;
    }

    @Override
    public Value eval() {
        final Value value1 = expr1.eval();
        final Value value2 = expr2.eval();

        if (value1 instanceof NumberValue && value2 instanceof NumberValue) {
            return switch (operation) {
                case '+' -> new NumberValue(value1.asDouble() + value2.asDouble());
                case '-' -> new NumberValue(value1.asDouble() - value2.asDouble());
                case '*' -> new NumberValue(value1.asDouble() * value2.asDouble());
                case '/' -> {
                    if (value2.asDouble() == 0) throw new RuntimeException("Деление на ноль");
                    yield new NumberValue(value1.asDouble() / value2.asDouble());
                }
                case '%' -> {
                    if (value2.asDouble() == 0) throw new RuntimeException("Деление на ноль");
                    yield new NumberValue(value1.asDouble() % value2.asDouble());
                }
                case '^' -> new NumberValue(Math.pow(value1.asDouble(), value2.asDouble()));
                default -> throw new RuntimeException("Неизвестный оператор '" + operation + "'");
            };
        }
        if ((value1 instanceof StringValue && value2 instanceof StringValue)
                || (value1 instanceof ArrayValue && value2 instanceof  StringValue
                || (value1 instanceof StringValue && value2 instanceof ArrayValue))
                || (value1 instanceof  NumberValue && (value2 instanceof StringValue || value2 instanceof ArrayValue))) {
            return switch (operation) {
                case '+' -> new StringValue(value1.asString() + value2.asString());
                default -> throw new RuntimeException("Нельзя делать операцию '" + operation + "' для строк/строки и массива/числа и строки/числа и массива");
            };
        }
        if (value1 instanceof StringValue && value2 instanceof NumberValue) {
            return switch (operation) {
                case '+' -> new StringValue(value1.asString() + value2.asString());
                case '*' -> new StringValue(LibFunctions.multiplyString(value1.asString(), (int)value2.asDouble()));
                default -> throw new RuntimeException("Нельзя делать операцию '" + operation + "' для строки и числа");
            };
        }
        if (value1 instanceof ArrayValue && value2 instanceof ArrayValue) {
            return switch (operation) {
                case '+' -> {
                    Value[] result = new Value[((ArrayValue) value1).getValue().length + ((ArrayValue) value2).getValue().length];
                    System.arraycopy(((ArrayValue) value1).getValue(), 0, result, 0, ((ArrayValue) value1).getValue().length);
                    System.arraycopy(((ArrayValue) value2).getValue(), 0, result, ((ArrayValue) value1).getValue().length, ((ArrayValue) value2).getValue().length);

                    yield new ArrayValue(result);
                }
                default -> throw new RuntimeException("Нельзя сделать операцию '" + operation + "' для массивов");
            };
        }
        throw new RuntimeException("Неизвестный тип значения - " + value1.getClass() + ", " + value2.getClass());
    }

    @Override
    public String toString() {
        return "(" + expr1 + " " + operation + " " + expr2 + ")";
    }
}
