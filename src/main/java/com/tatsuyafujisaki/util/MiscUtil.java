package com.tatsuyafujisaki.util;

import java.time.Duration;

public final class MiscUtil {
    private static final StackWalker STACK_WALKER = StackWalker.getInstance();

    private MiscUtil() {}

    public static String currentMethodName() {
        return STACK_WALKER.walk(frames -> frames
                .skip(1)
                .findFirst()
                .map(StackWalker.StackFrame::getMethodName)
                .orElseThrow());
    }

    public static void sleep(Duration duration) {
        try {
            Thread.sleep(duration);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println(e.getMessage());
        }
    }
}
