package com.tatsuyafujisaki.example.functional;

import com.tatsuyafujisaki.util.MiscUtil;
import java.util.function.BooleanSupplier;
import java.util.function.DoubleSupplier;
import java.util.function.IntSupplier;
import java.util.function.Supplier;

/// [BooleanSupplier]
/// [DoubleSupplier]
/// [IntSupplier]
/// [Supplier]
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

    private void booleanSupplierExample() {
        IO.println(MiscUtil.currentMethodName());
        BooleanSupplier supplier = () -> true;
        IO.println(supplier.getAsBoolean());
    }

    private void doubleSupplierExample() {
        IO.println(MiscUtil.currentMethodName());
        DoubleSupplier supplier = () -> 1.2;
        IO.println(supplier.getAsDouble());
    }

    private void intSupplierExample() {
        IO.println(MiscUtil.currentMethodName());
        IntSupplier supplier = () -> 1;
        IO.println(supplier.getAsInt());
    }

    private void supplierExample() {
        IO.println(MiscUtil.currentMethodName());
        Supplier<String> supplier = () -> "🍎";
        IO.println(supplier.get());
    }
}
