package evsik.lapka.parser.ast;

import evsik.lapka.lib.Functions;
import evsik.lapka.lib.UserDefinedFunction;
import evsik.lapka.parser.ast.statements.Statement;

import java.util.List;

public class FunctionDefineStatement implements Statement {
    private final String name;
    private final List<String> argNames;
    private final Statement body;

    public FunctionDefineStatement(String name, List<String> argNames, Statement body) {
        this.name = name;
        this.argNames = argNames;
        this.body = body;
    }

    @Override
    public void execute() {
        Functions.set(name, new UserDefinedFunction(argNames, body));
    }

    @Override
    public String toString() {
        return "FunctionDefine(" + name + ")" + argNames + body;
    }
}
