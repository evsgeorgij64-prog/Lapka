package evsik.lapka.lib;

import evsik.lapka.lib.values.NumberValue;
import evsik.lapka.lib.values.Value;

import java.util.HashMap;
import java.util.Map;
import java.util.Stack;

public class Variables {
    private static Map<String, Value> variables;
    private static final Stack<Map<String, Value>> stack;

    static {
        stack = new Stack<>();
        variables = new HashMap<String, Value>();
        variables.put("ПИ", new NumberValue(Math.PI));
        variables.put("ЭЙЛЕР", new NumberValue(Math.E));
        variables.put("ЛАПКА", new NumberValue(9.9));
        variables.put("ЗОЛ_СЕЧ", new NumberValue(1.6180339887));
    }

    public static boolean isExists(String key) {
        return variables.containsKey(key);
    }

    public static Value get(String key) {
        if (!isExists(key)) return new NumberValue(0);

        return variables.get(key);
    }

    public static void set(String key, Value value) {
        variables.put(key, value);
    }

    public static void push() {
        stack.push(new HashMap<>(variables));
    }

    public static void pop() {
        variables = stack.pop();
    }
}