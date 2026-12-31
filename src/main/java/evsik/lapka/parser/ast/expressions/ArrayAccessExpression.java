package evsik.lapka.parser.ast.expressions;

import evsik.lapka.lib.Variables;
import evsik.lapka.lib.values.*;

public class ArrayAccessExpression implements Expression {

    private final String name;
    private final Expression index;

    public ArrayAccessExpression(String name, Expression index) {
        this.name = name;
        this.index = index;
    }

    @Override
    public Value eval() {
        final Value var = Variables.get(name);
        if (var == null) {
            throw new RuntimeException("Нет переменной '" + name + "'. Создайте!");
        }
        if (!(var instanceof ArrayValue array)) {
            throw new RuntimeException("'" + name + "' — это не массив");
        }

        final int idx = (int) index.eval().asDouble();

        if (idx < 0 || idx >= array.getValue().length) {
            throw new RuntimeException(
                    "Индекс " + idx + " вне границ массива '" + name + "' (размер " + array.getValue().length + ")"
            );
        }

        return array.get(idx);
    }

    @Override
    public String toString() {
        return name + "[" + index + "]";
    }
}