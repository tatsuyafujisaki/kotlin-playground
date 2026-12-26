package com.tatsuyafujisaki.example.completable;

import com.tatsuyafujisaki.util.MiscUtil;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Consumer;

/// [CompletableFuture]
public class CompletableFutureExample {
    void main() {
        example1();
        example2();
    }

    private void example1() {
        var methodName = MiscUtil.currentMethodName();

        try {
            var data = wrapCallbackApi(this::callbackBasedApi).join();
            IO.println(methodName + " succeeded: " + data);
        } catch (CompletionException e) {
            var cause = Objects.requireNonNullElse(e.getCause(), e);
            System.err.println(methodName + " failed: " + cause.getMessage());
        }
    }

    private void example2() {
        var methodName = MiscUtil.currentMethodName();

        wrapCallbackApi(this::callbackBasedApi)
                .whenComplete((data, throwable) -> {
                            if (throwable == null) {
                                IO.println(methodName + " succeeded: " + data);
                            } else {
                                System.err.println(methodName + " failed: " + throwable.getMessage());
                            }
                        }
                );
    }

    private <T> CompletableFuture<T> wrapCallbackApi(CallbackBasedApi<T> operation) {
        var future = new CompletableFuture<T>();
        operation.execute(future::complete, future::completeExceptionally);
        return future;
    }

    private void callbackBasedApi(Consumer<String> onSuccess, Consumer<Exception> onError) {
        try {
            mayThrowException();
            onSuccess.accept("🍎");
        } catch (Exception e) {
            onError.accept(e);
        }
    }

    private void mayThrowException() {
        if (ThreadLocalRandom.current().nextBoolean()) {
            throw new RuntimeException("💀");
        }
    }
}
