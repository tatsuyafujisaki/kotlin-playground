package com.tatsuyafujisaki.example.functional;

import com.tatsuyafujisaki.util.MiscUtil;
import java.util.function.BiFunction;
import java.util.function.DoubleFunction;
import java.util.function.Function;
import java.util.function.IntFunction;

/// [BiFunction]
/// [DoubleFunction]
/// [Function]
/// [IntFunction]
public class FunctionExample {
    void main() {
        biFunctionExample();
        IO.println("--");

        doubleFunctionExample();
        IO.println("--");

        functionExample();
        IO.println("--");

        intFunctionExample();
        IO.println("--");
    }

    private static void biFunctionExample() {
        IO.println(MiscUtil.currentMethodName());
        BiFunction<String, String, String> function = (s1, s2) -> s1 + s2;
        IO.println(
                function
                        .andThen(s -> formatKeyValue("andThen", s))
                        .apply("🍎", "🍏")
        );
    }

    private static void doubleFunctionExample() {
        IO.println(MiscUtil.currentMethodName());
        DoubleFunction<String> function = x -> x + "🍎";
        IO.println(function.apply(1.2));
    }

    private static void functionExample() {
        IO.println(MiscUtil.currentMethodName());
        Function<String, String> function = s -> s + "🍏";
        IO.println(
                function
                        .andThen(s -> formatKeyValue("andThen", s))
                        .compose(s -> formatKeyValue("compose", s))
                        .apply("🍎")
        );
    }

    private static void intFunctionExample() {
        IO.println(MiscUtil.currentMethodName());
        IntFunction<String> function = n -> n + "🍎";
        IO.println(function.apply(1));
    }

    private static String formatKeyValue(String key, Object value) {
        return "(" + key + ": " + value + ")";
    }
}
