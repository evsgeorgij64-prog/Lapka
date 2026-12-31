package evsik.lapka.parser.ast.statements;

import evsik.lapka.lib.values.Value;
import evsik.lapka.parser.ast.expressions.Expression;

public class ExpressionStatement implements Statement {
    private final Expression expression;
    private Value lastEval;

    public ExpressionStatement(Expression expression) {
        this.expression = expression;
    }

    @Override
    public void execute() {
        lastEval = expression.eval();
    }

    @Override
    public String toString() {
        if (lastEval == null) return "ExpressionStatement[?]";
        return "ExpressionStatement[" + lastEval + "]";
    }
}