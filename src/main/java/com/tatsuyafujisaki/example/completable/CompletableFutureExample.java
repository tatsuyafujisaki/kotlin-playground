package com.tatsuyafujisaki.example.completable;

import com.tatsuyafujisaki.util.MiscUtil;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Consumer;

/// [CompletableFuture](https://docs.oracle.com/en/java/javase/27/docs/api/java.base/java/util/concurrent/CompletableFuture.html)
public class CompletableFutureExample {
    void main() {
        example1();
        example2();
    }

    private static void example1() {
        var methodName = MiscUtil.currentMethodName();

        try {
            var data = wrapCallbackApi(CompletableFutureExample::callbackBasedApi).join();
            IO.println(methodName + " succeeded: " + data);
        } catch (CompletionException e) {
            var cause = e.getCause() != null ? e.getCause() : e;
            System.err.println(methodName + " failed: " + cause.getMessage());
        }
    }

    private static void example2() {
        var methodName = MiscUtil.currentMethodName();

        wrapCallbackApi(CompletableFutureExample::callbackBasedApi)
                .whenComplete((data, throwable) -> {
                            if (throwable == null) {
                                IO.println(methodName + " succeeded: " + data);
                            } else {
                                System.err.println(methodName + " failed: " + throwable.getMessage());
                            }
                        }
                );
    }

    private static <T> CompletableFuture<T> wrapCallbackApi(CallbackBasedApi<T> operation) {
        var future = new CompletableFuture<T>();
        operation.execute(future::complete, future::completeExceptionally);
        return future;
    }

    private static void callbackBasedApi(Consumer<String> onSuccess, Consumer<Exception> onError) {
        try {
            mayThrowException();
            onSuccess.accept("🍎");
        } catch (Exception e) {
            onError.accept(e);
        }
    }

    private static void mayThrowException() {
        if (ThreadLocalRandom.current().nextBoolean()) {
            throw new RuntimeException("💀");
        }
    }
}
