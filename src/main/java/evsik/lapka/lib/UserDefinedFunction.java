package evsik.lapka.lib;

import evsik.lapka.lib.values.NumberValue;
import evsik.lapka.lib.values.Value;
import evsik.lapka.parser.ast.statements.ReturnStatement;
import evsik.lapka.parser.ast.statements.Statement;

import java.util.List;

public class UserDefinedFunction implements Function {
    private final List<String> argNames;
    private final Statement body;

    public UserDefinedFunction(List<String> argNames, Statement body) {
        this.argNames = argNames;
        this.body = body;
    }

    public int getArgsCount() {
        return argNames.size();
    }

    public String getArgName(int index) {
        if (index < 0 || index >= getArgsCount()) return "";
        return argNames.get(index);
    }

    @Override
    public Value execute(Value... args) {
        try {
            body.execute();
        }
        catch (ReturnStatement rt) {
            return rt.getResult();
        }
        return new NumberValue(0);
    }
}