package evsik.lapka.lib;

import evsik.lapka.lib.values.*;
import evsik.lapka.parser.ast.statements.ArrayAssignmentStatement;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.Scanner;

public class Functions {
    private static final Scanner scanner = new Scanner(System.in);
    private static final NumberValue ZERO = new NumberValue(0);
    private static final Map<String, Function> functions;

    static {
        functions = new HashMap<String, Function>();

        functions.put("син", args -> {
            if (args.length != 1) throw new RuntimeException("В лапе син нужен 1 аргумент, а не " + args.length);
            return new NumberValue(Math.sin(args[0].asDouble()));
        });
        functions.put("кос", args -> {
            if (args.length != 1) throw new RuntimeException("В лапе кос нужен 1 аргумент, а не " + args.length);
            return new NumberValue(Math.cos(args[0].asDouble()));
        });
        functions.put("корень", args -> {
            if (args.length != 1) throw new RuntimeException("В лапе корень нужен 1 аргумент, а не " + args.length);
            return new NumberValue(Math.sqrt(args[0].asDouble()));
        });
        functions.put("модуль", args -> {
            if (args.length != 1) throw new RuntimeException("В лапе модуль нужен 1 аргумент, а не " + args.length);
            return new NumberValue(Math.abs(args[0].asDouble()));
        });
        functions.put("тан", args -> {
            if (args.length != 1) throw new RuntimeException("В лапе тан нужен 1 аргумент, а не " + args.length);
            return new NumberValue(Math.tan(args[0].asDouble()));
        });
        functions.put("атан", args -> {
            if (args.length != 1) throw new RuntimeException("В лапе атан нужен 1 аргумент, а не " + args.length);
            return new NumberValue(Math.atan(args[0].asDouble()));
        });
        functions.put("лог", args -> {
            if (args.length != 1) throw new RuntimeException("В лапе лог нужен 1 аргумент, а не " + args.length);
            return new NumberValue(Math.log(args[0].asDouble()));
        });

        functions.put("сказать", args -> {
            StringBuilder buffer = new StringBuilder();

            for (Value arg : args) {
                buffer.append(arg.asString());
            }

            buffer.append('\n');
            System.out.print(buffer);
            return ZERO;
        });
        functions.put("мяу", args -> {
            StringBuilder buffer = new StringBuilder();

            for (Value arg : args) {
                buffer.append(arg.asString().toLowerCase());
            }

            final int lastCharIndex = buffer.length() - 1;
            char lastChar = buffer.charAt(lastCharIndex);

            while (lastChar == ' ') {
                buffer.deleteCharAt(buffer.length() - 1);
                lastChar = buffer.charAt(buffer.length() - 1);
            }

            if (lastChar == '.' || lastChar == '!') buffer.deleteCharAt(buffer.length() - 1);

            buffer.append("!\n");
            System.out.print(buffer);
            return ZERO;
        });

        functions.put("ввод", args -> {
            if (args.length != 1) throw new RuntimeException("В лапе ввод нужен 1 аргумент, а не " + args.length);
            StringBuilder buffer = new StringBuilder();
            for (Value arg : args) {
                buffer.append(arg);
            }
            buffer.append(' ');
            System.out.print(buffer);

            String input = scanner.nextLine();

            return new StringValue(input);
        });

        functions.put("как_число", args -> {
            if (args.length != 1) throw new RuntimeException("В лапе как_число нужен 1 аргумент, а не " + args.length);
            return new NumberValue(args[0].asDouble());
        });
        functions.put("как_строка", args -> {
            if (args.length != 1) throw new RuntimeException("В лапе как_строка нужен 1 аргумент, а не " + args.length);
            return new StringValue(args[0].asString());
        });
        functions.put("как_бул", args -> {
            if (args.length != 1) throw new RuntimeException("В лапе как_бул нужен 1 аргумент, а не " + args.length);
            return new BooleanValue(args[0].asBoolean());
        });

        functions.put("новый_массив", args -> {
            final Value[] array = new Value[args.length];
            System.arraycopy(args, 0, array, 0, args.length);

            return new ArrayValue(array);
        });

        functions.put("длина", args -> {
            if (args.length != 1) throw new RuntimeException("В лапе длина нужен 1 аргумент, а не " + args.length);

            if (args[0] instanceof ArrayValue)
                return new NumberValue(((ArrayValue) args[0]).getValue().length);

            return new NumberValue(args[0].asString().length());
        });

//        functions.put("сообщить", args -> {
//            if (args.length != 2) throw new RuntimeException("В функции сообщить нужно 2 аргумента, а не " + args.length);
//            try {
//                get(args[0].asString()).execute();
//            }
//        });
    }

    public static boolean isExists(String key) {
        return functions.containsKey(key);
    }

    public static Function get(String key) {
        if (!isExists(key)) throw new RuntimeException("Не существует функции '" + key + "'");

        return functions.get(key);
    }

    public static void set(String key, Function function) {
        functions.put(key, function);
    }
}