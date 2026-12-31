package evsik.lapka.lib;

public class LibFunctions {
    public static String multiplyString(String first, int second) {
        StringBuilder buffer = new StringBuilder();
        buffer.append(first);
        for (int i = 1; i < second; i++) {
            buffer.append(first);
        }

        return buffer.toString();
    }
}