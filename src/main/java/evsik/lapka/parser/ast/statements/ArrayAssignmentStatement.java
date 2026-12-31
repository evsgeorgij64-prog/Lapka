package evsik.lapka.parser.ast.statements;

import evsik.lapka.lib.Variables;
import evsik.lapka.lib.values.ArrayValue;
import evsik.lapka.lib.values.Value;
import evsik.lapka.parser.ast.expressions.Expression;

public class ArrayAssignmentStatement implements Statement {
    private final String name;
    private final Expression index;
    private final Expression value;

    public ArrayAssignmentStatement(String name, Expression index, Expression value) {
        this.name = name;
        this.index = index;
        this.value = value;
    }

    @Override
    public void execute() {
        final Value variable = Variables.get(name);
        if (variable instanceof ArrayValue array) {
            array.set((int) index.eval().asDouble(), value.eval());

            return;
        }
        throw new RuntimeException("Это не массив, чтобы выбирать значение по индексу");
    }

    @Override
    public String toString() {
        return String.format("%s[%s] = %s", name, index, value);
    }
}