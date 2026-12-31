package evsik.lapka.parser.ast.statements;

import evsik.lapka.lib.values.Value;
import evsik.lapka.parser.ast.expressions.Expression;

public class ReturnStatement extends RuntimeException implements Statement {
    private final Expression returns;
    private Value result;

    public ReturnStatement(Expression returns) {
        this.returns = returns;
    }

    public Value getResult() {
        return result;
    }

    @Override
    public void execute() {
        result = returns.eval();
        throw this;
    }

    @Override
    public String toString() {
        if (result == null) return "Return[?]";
        return "Return[" + result + "]";
    }
}
