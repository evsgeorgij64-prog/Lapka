package evsik.lapka.lib;

import evsik.lapka.lib.values.Value;

public interface Function {
    Value execute(Value... args);
}