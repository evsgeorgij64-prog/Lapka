package evsik.lapka.parser.ast.statements;

import evsik.lapka.lib.Variables;
import evsik.lapka.lib.values.Value;
import evsik.lapka.parser.ast.expressions.Expression;

public class AssignmentStatement implements Statement {
    private final String name;
    private final Expression expression;
    private final boolean isDeclaration;
    private Value lastValue;

    public AssignmentStatement(String name, Expression expression, boolean isDeclaration) {
        this.name = name;
        this.expression = expression;
        this.isDeclaration = isDeclaration;
    }

    @Override
    public void execute() {
        if (!isDeclaration && !Variables.isExists(name)) {
            throw new RuntimeException("Не существует переменной '" + name + "'. Создайте!");
        }
        final Value result = expression.eval();
        Variables.set(name, result);
        lastValue = result;
    }

    @Override
    public String toString() {
        return lastValue != null
                ? name + " = " + lastValue
                : name + " = " + expression;
    }
}