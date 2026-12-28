package by.andd3dfx.logger;

import java.io.StringWriter;

public class LogsCollector {

    private static final StringWriter writer = new StringWriter();

    public static void append(String s) {
        writer.append(s).append(System.lineSeparator());
    }

    public static String text() {
        return writer.toString();
    }

    public static void clear() {
        writer.getBuffer().setLength(0);
    }
}
