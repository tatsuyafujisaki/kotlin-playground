package com.tatsuyafujisaki.example.functional;

import com.tatsuyafujisaki.util.MiscUtil;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;
import java.util.function.IntConsumer;
import java.util.function.ObjDoubleConsumer;
import java.util.function.ObjIntConsumer;

/// [BiConsumer](https://docs.oracle.com/en/java/javase/27/docs/api/java.base/java/util/function/BiConsumer.html)
/// [Consumer](https://docs.oracle.com/en/java/javase/27/docs/api/java.base/java/util/function/Consumer.html)
/// [DoubleConsumer](https://docs.oracle.com/en/java/javase/27/docs/api/java.base/java/util/function/DoubleConsumer.html)
/// [IntConsumer](https://docs.oracle.com/en/java/javase/27/docs/api/java.base/java/util/function/IntConsumer.html)
/// [ObjDoubleConsumer](https://docs.oracle.com/en/java/javase/27/docs/api/java.base/java/util/function/ObjDoubleConsumer.html)
/// [ObjIntConsumer](https://docs.oracle.com/en/java/javase/27/docs/api/java.base/java/util/function/ObjIntConsumer.html)
public class ConsumerExample {
    void main() {
        biConsumerExample();
        IO.println("--");

        consumerExample();
        IO.println("--");

        doubleConsumerExample();
        IO.println("--");

        intConsumerExample();
        IO.println("--");

        objDoubleConsumerExample();
        IO.println("--");

        objIntConsumerExample();
        IO.println("--");
    }

    private static void biConsumerExample() {
        IO.println(MiscUtil.currentMethodName());
        BiConsumer<String, String> consumer = (s1, s2) -> IO.println(s1 + s2);
        consumer.andThen(consumer).accept("🍎", "🍊");
    }

    private static void consumerExample() {
        IO.println(MiscUtil.currentMethodName());
        Consumer<String> consumer = IO::println;
        consumer.andThen(consumer).accept("🍎");
    }

    private static void doubleConsumerExample() {
        IO.println(MiscUtil.currentMethodName());
        DoubleConsumer consumer = IO::println;
        consumer.andThen(consumer).accept(1.2);
    }

    private static void intConsumerExample() {
        IO.println(MiscUtil.currentMethodName());
        IntConsumer consumer = IO::println;
        consumer.andThen(consumer).accept(1);
    }

    private static void objDoubleConsumerExample() {
        IO.println(MiscUtil.currentMethodName());
        ObjDoubleConsumer<String> consumer = (s, x) -> IO.println(s + x);
        consumer.accept("🍎", 1.2);
    }

    private static void objIntConsumerExample() {
        IO.println(MiscUtil.currentMethodName());
        ObjIntConsumer<String> consumer = (s, x) -> IO.println(s + x);
        consumer.accept("🍎", 1);
    }
}
