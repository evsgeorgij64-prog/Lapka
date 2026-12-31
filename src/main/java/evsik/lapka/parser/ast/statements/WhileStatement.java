package evsik.lapka.parser.ast.statements;

import evsik.lapka.parser.ast.expressions.Expression;

public class WhileStatement implements Statement {
    private final Expression condition;
    private final Statement body;

    public WhileStatement(Expression condition, Statement body) {
        this.condition = condition;
        this.body = body;
    }

    @Override
    public void execute() {
        while (condition.eval().asBoolean()) {
            try {
                body.execute();
            } catch (BreakStatement e) {
                break;
            }
            catch (ContinueStatement e) {
                // continue;
            }
        }
    }

    @Override
    public String toString() {
        return "While " + condition + body;
    }
}