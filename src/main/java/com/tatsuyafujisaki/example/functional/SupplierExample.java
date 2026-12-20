package com.tatsuyafujisaki.example.functional;

import com.tatsuyafujisaki.util.MiscUtil;
import java.util.function.BooleanSupplier;
import java.util.function.DoubleSupplier;
import java.util.function.IntSupplier;
import java.util.function.Supplier;

/// [BooleanSupplier](https://docs.oracle.com/en/java/javase/27/docs/api/java.base/java/util/function/BooleanSupplier.html)
/// [DoubleSupplier](https://docs.oracle.com/en/java/javase/27/docs/api/java.base/java/util/function/DoubleSupplier.html)
/// [IntSupplier](https://docs.oracle.com/en/java/javase/27/docs/api/java.base/java/util/function/IntSupplier.html)
/// [Supplier](https://docs.oracle.com/en/java/javase/27/docs/api/java.base/java/util/function/Supplier.html)
public class SupplierExample {
    void main() {
        booleanSupplierExample();
        IO.println("--");

        doubleSupplierExample();
        IO.println("--");

        intSupplierExample();
        IO.println("--");

        supplierExample();
        IO.println("--");
    }

    private static void booleanSupplierExample() {
        IO.println(MiscUtil.currentMethodName());
        BooleanSupplier supplier = () -> true;
        IO.println(supplier.getAsBoolean());
    }

    private static void doubleSupplierExample() {
        IO.println(MiscUtil.currentMethodName());
        DoubleSupplier supplier = () -> 1.2;
        IO.println(supplier.getAsDouble());
    }

    private static void intSupplierExample() {
        IO.println(MiscUtil.currentMethodName());
        IntSupplier supplier = () -> 1;
        IO.println(supplier.getAsInt());
    }

    private static void supplierExample() {
        IO.println(MiscUtil.currentMethodName());
        Supplier<String> supplier = () -> "🍎";
        IO.println(supplier.get());
    }
}
