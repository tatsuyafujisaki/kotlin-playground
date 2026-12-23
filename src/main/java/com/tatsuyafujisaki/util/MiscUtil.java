package com.tatsuyafujisaki.util;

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
}
