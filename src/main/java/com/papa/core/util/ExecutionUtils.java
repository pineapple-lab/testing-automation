package com.papa.core.util;

import com.microsoft.playwright.PlaywrightException;
import com.microsoft.playwright.TimeoutError;
import org.opentest4j.AssertionFailedError;

import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ExecutionUtils {

    private static final String PROJECT_PACKAGE = "com.papa";
    private static final String HELPERS_PACKAGE = "com.papa.core.action.";
    private static final int CALL_LOG_LINES = 4;
    private static final Pattern LOCATOR = Pattern.compile("waiting for locator\\((.*)\\)\\s*$", Pattern.MULTILINE);

    public void runSafely(Runnable testSteps) {
        try {
            testSteps.run();
        } catch (PlaywrightException e) {
            if (isBrowserClosed(e)) {
                System.out.println("\nEjecucion detenida por cierre del navegador.");
                return;
            }
            AssertionFailedError failure = new AssertionFailedError("\n" + summarize(e));
            failure.setStackTrace(new StackTraceElement[0]);
            throw failure;
        }
    }

    private String summarize(PlaywrightException e) {
        String raw = e.getMessage() == null ? "" : e.getMessage();
        String lower = raw.toLowerCase();

        String type = lower.contains("strict mode violation") ? "SELECTOR AMBIGUO"
                : lower.contains("intercepts pointer events") ? "ELEMENTO TAPADO"
                : e instanceof TimeoutError && lower.contains("waiting for locator")
                && !lower.contains("resolved to") ? "SELECTOR NO ENCONTRADO"
                : e instanceof TimeoutError && lower.contains("resolved to") ? "ELEMENTO ENCONTRADO PERO NO UTILIZABLE"
                : e instanceof TimeoutError ? "TIMEOUT"
                : lower.contains("net::err_") ? "ERROR DE RED"
                : "ERROR DE PLAYWRIGHT";

        StringBuilder sb = new StringBuilder("[" + type + "] " + extractDetail(raw));

        Matcher loc = LOCATOR.matcher(raw);
        if (loc.find()) {
            sb.append("\nSelector: ").append(loc.group(1));
        }

        StackTraceElement[] frames = projectFrames(e);
        if (frames.length > 0) {
            sb.append("\nOrigen:   ").append(describe(originFrame(frames)));
        }

        List<String> callLog = callLog(raw);
        if (!callLog.isEmpty()) {
            sb.append("\nCall log:");
            callLog.forEach(l -> sb.append("\n  ").append(l));
        }

        String hint = TestContext.reproduceHint();
        if (!hint.isEmpty()) {
            sb.append("\n").append(hint);
        }
        return sb.toString();
    }

    private String extractDetail(String raw) {
        for (String line : raw.split("\\R")) {
            String l = line.trim();
            if (l.startsWith("message=")) {
                return l.substring("message=".length()).replaceAll("^'|'$", "").trim();
            }
        }
        return raw.lines().findFirst().orElse("").trim();
    }

    private List<String> callLog(String raw) {
        int start = raw.indexOf("Call log:");
        if (start < 0) {
            return List.of();
        }
        return raw.substring(start).lines()
                .skip(1)
                .map(String::trim)
                .filter(l -> !l.isEmpty() && !LOCATOR.matcher(l).find())
                .limit(CALL_LOG_LINES)
                .toList();
    }

    private StackTraceElement[] projectFrames(Throwable t) {
        return Arrays.stream(t.getStackTrace())
                .filter(f -> f.getClassName().startsWith(PROJECT_PACKAGE))
                .toArray(StackTraceElement[]::new);
    }

    private StackTraceElement originFrame(StackTraceElement[] frames) {
        return Arrays.stream(frames)
                .filter(f -> !f.getClassName().startsWith(HELPERS_PACKAGE))
                .findFirst()
                .orElse(frames[0]);
    }

    private String describe(StackTraceElement f) {
        String cls = f.getClassName();
        return cls.substring(cls.lastIndexOf('.') + 1) + "." + f.getMethodName()
                + " (" + f.getFileName() + ":" + f.getLineNumber() + ")";
    }

    private boolean isBrowserClosed(PlaywrightException e) {
        String msg = e.getMessage();
        if (msg == null) {
            return false;
        }
        String lower = msg.toLowerCase();
        return lower.contains("target page, context or browser has been closed")
                || lower.contains("target closed")
                || lower.contains("browser has been closed")
                || lower.contains("page closed")
                || lower.contains("connection closed");
    }
}