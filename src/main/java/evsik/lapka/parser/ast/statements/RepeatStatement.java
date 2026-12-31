package evsik.lapka.parser.ast.statements;

public class RepeatStatement implements Statement {
    private final double from;
    private final double to;
    private final Statement body;

    public RepeatStatement(double from, double to, Statement body) {
        this.from = from;
        this.to = to;
        this.body = body;
    }

    @Override
    public void execute() {
        for (double i = from; i <= to; i++) {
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
        return "Repeat(from " + from + " to " + to + ")" + body;
    }
}