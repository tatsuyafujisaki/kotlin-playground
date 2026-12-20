package com.tatsuyafujisaki.example.functional;

import com.tatsuyafujisaki.util.MiscUtil;
import java.util.function.BiPredicate;
import java.util.function.DoublePredicate;
import java.util.function.IntPredicate;
import java.util.function.Predicate;

/// [BiPredicate](https://docs.oracle.com/en/java/javase/27/docs/api/java.base/java/util/function/BiPredicate.html)
/// [DoublePredicate](https://docs.oracle.com/en/java/javase/27/docs/api/java.base/java/util/function/DoublePredicate.html)
/// [IntPredicate](https://docs.oracle.com/en/java/javase/27/docs/api/java.base/java/util/function/IntPredicate.html)
/// [Predicate](https://docs.oracle.com/en/java/javase/27/docs/api/java.base/java/util/function/Predicate.html)
public class PredicateExample {
    void main() {
        biPredicateExample();
        IO.println("--");

        doublePredicateExample();
        IO.println("--");

        predicateExample();
        IO.println("--");

        intPredicateExample();
        IO.println("--");
    }

    @SuppressWarnings("ConstantConditions")
    private static void biPredicateExample() {
        IO.println(MiscUtil.currentMethodName());
        BiPredicate<String, String> predicate = (s1, s2) -> s1.equals("🍎") && s2.equals("🍊");
        IO.println(predicate.and(predicate).or(predicate).negate().test("🍎", "🍊"));
    }

    @SuppressWarnings("ConstantConditions")
    private static void doublePredicateExample() {
        IO.println(MiscUtil.currentMethodName());
        DoublePredicate predicate = x -> x >= 0.0 && x <= 10.0;
        IO.println(predicate.and(predicate).or(predicate).negate().test(1.2));
    }

    @SuppressWarnings("ConstantConditions")
    private static void intPredicateExample() {
        IO.println(MiscUtil.currentMethodName());
        IntPredicate predicate = n -> n == 1;
        IO.println(predicate.and(predicate).or(predicate).negate().test(1));
    }

    @SuppressWarnings("ConstantConditions")
    private static void predicateExample() {
        IO.println(MiscUtil.currentMethodName());
        Predicate<String> predicate = (s) -> s.equals("🍎");
        IO.println(predicate.and(predicate).or(predicate).negate().test("🍎"));
    }
}
