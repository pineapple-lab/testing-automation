package com.papa.core.util;

public class TestContext {

    public static final String SEPARATOR = "-----------------------------------";

    private static final ThreadLocal<String> SEED = new ThreadLocal<>();
    private static final ThreadLocal<String> TEST = new ThreadLocal<>();

    public static void set(String seed, String testClass, String testMethod) {
        SEED.set(seed);
        TEST.set(testClass + "#" + testMethod);
    }

    public static String reproduceHint() {
        String seed = SEED.get();
        String test = TEST.get();
        if (seed == null || test == null) {
            return "";
        }
        return "\n" + SEPARATOR
                + "\nReproducir: mvn test -Dtest=" + test + " -Dseed=" + seed;
    }

    public static void clear() {
        SEED.remove();
        TEST.remove();
    }
}