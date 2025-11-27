package me.tr.express;

import me.tr.express.tokenizer.SimpleTokenizer;
import me.tr.trlogger.loggers.TrConsoleLogger;

public class Express {
    private static final TrConsoleLogger logger = new TrConsoleLogger();

    public static void main(String[] args) {
        getLogger().setDebug(true);

        String expression =
                "(81 + 45/3) + (72 / 6) · (14.2 - 9.2) - [ 120 ÷ (5 + 7) ] + 3^(4-2) − 18/ (3 · 2)";

        SimpleTokenizer parser = new SimpleTokenizer();

        System.out.println("Expression: " + parser.tokenize(expression));
    }

    public static TrConsoleLogger getLogger() {
        return logger;
    }

    public static void info(String msg) {
        getLogger().info(msg);
    }

    public static void warn(String msg) {
        getLogger().warn(msg);
    }

    public static void error(String msg) {
        getLogger().error(msg);
    }

    public static void debug(String msg) {
        getLogger().debug(msg);
    }
}