package evsik.lapka.parser.ast.expressions;

import evsik.lapka.lib.values.Value;

public interface Expression {
    Value eval();
}
