package com.tatsuyafujisaki.example.functional;

import com.tatsuyafujisaki.util.MiscUtil;
import java.util.function.BiPredicate;
import java.util.function.DoublePredicate;
import java.util.function.IntPredicate;
import java.util.function.Predicate;

/// [BiPredicate]
/// [DoublePredicate]
/// [IntPredicate]
/// [Predicate]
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

    private static void biPredicateExample() {
        IO.println(MiscUtil.currentMethodName());
        BiPredicate<String, String> isAppleAndOrange = (s1, s2) -> s1.equals("🍎") && s2.equals("🍊");
        BiPredicate<String, String> hasSameLength = (s1, s2) -> s1.length() == s2.length();
        BiPredicate<String, String> isBothEmpty = (s1, s2) -> s1.isEmpty() && s2.isEmpty();
        IO.println(isAppleAndOrange.and(hasSameLength).or(isBothEmpty).negate().test("🍎", "🍊"));
    }

    private static void doublePredicateExample() {
        IO.println(MiscUtil.currentMethodName());
        DoublePredicate isNonNegative = x -> x >= 0.0;
        DoublePredicate isAtMostTen = x -> x <= 10.0;
        DoublePredicate isNaN = Double::isNaN;
        IO.println(isNonNegative.and(isAtMostTen).or(isNaN).negate().test(1.2));
    }

    private static void intPredicateExample() {
        IO.println(MiscUtil.currentMethodName());
        IntPredicate isPositive = n -> n > 0;
        IntPredicate isOdd = n -> n % 2 != 0;
        IntPredicate isZero = n -> n == 0;
        IO.println(isPositive.and(isOdd).or(isZero).negate().test(1));
    }

    private static void predicateExample() {
        IO.println(MiscUtil.currentMethodName());
        Predicate<String> isNotEmpty = s -> !s.isEmpty();
        Predicate<String> isApple = s -> s.equals("🍎");
        Predicate<String> isOrange = s -> s.equals("🍊");
        IO.println(isNotEmpty.and(isApple).or(isOrange).negate().test("🍎"));
    }
}
