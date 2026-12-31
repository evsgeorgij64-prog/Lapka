package evsik.lapka.parser.ast.expressions;

import evsik.lapka.lib.Function;
import evsik.lapka.lib.Functions;
import evsik.lapka.lib.UserDefinedFunction;
import evsik.lapka.lib.Variables;
import evsik.lapka.lib.values.Value;

import java.util.ArrayList;
import java.util.List;

public class FunctionalExpression implements Expression {
    private final String name;
    private final List<Expression> args;

    public FunctionalExpression(String name) {
        this.name = name;
        this.args = new ArrayList<>();
    }

    public FunctionalExpression(String name, List<Expression> args) {
        this.name = name;
        this.args = args;
    }

    public void addArgument(Expression arg) {
        args.add(arg);
    }

    @Override
    public Value eval() {
        final int size = args.size();

        final Value[] values = new Value[size];
        for (int i = 0; i < size; i++) {
            values[i] = args.get(i).eval();
        }

        final Function function = Functions.get(name);
        if (function instanceof UserDefinedFunction) {
            final UserDefinedFunction userFunction = (UserDefinedFunction) function;
            int argsCount = userFunction.getArgsCount();
            if (argsCount != size) {
                String word1 = "нужно";
                String word2 = "аргументов";
                if (argsCount == 1) {
                    word1 = "нужен";
                    word2 = "аргумент";
                }
                else if (argsCount == 2 || argsCount == 3 || argsCount == 4) word2 = "аргумента";

                throw new RuntimeException("В лапе " + name + " " + word1 + " " + argsCount + " " + word2 + ", а не " + size);
            }

            Variables.push();
            for (int i = 0; i < size; i++) {
                Variables.set(userFunction.getArgName(i), values[i]);
            }
            final Value result = function.execute(values);
            Variables.pop();
            return result;
        }

        return function.execute(values);
    }

    @Override
    public String toString() {
        return "";
    }
}