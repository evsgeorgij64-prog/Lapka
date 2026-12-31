package evsik.lapka.parser.ast.statements;

import evsik.lapka.parser.ast.expressions.Expression;

public class IfStatement implements Statement {
    private final Expression condition;
    private final Statement ifStatement;
    private final Statement elseStatement;

    public IfStatement(Expression condition, Statement ifStatement, Statement elseStatement) {
        this.condition = condition;
        this.ifStatement = ifStatement;
        this.elseStatement = elseStatement;
    }

    @Override
    public void execute() {
        final boolean result = condition.eval().asBoolean();
        if (result)
            ifStatement.execute();
        else if (elseStatement != null)
            elseStatement.execute();
    }

    @Override
    public String toString() {
        return "If " + condition + ifStatement + " Else " + elseStatement;
    }
}
