package com.janboerman.invsee.utils;

import java.util.Collection;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicInteger;

public final class CompletableFutureHelper {

    private CompletableFutureHelper() {
    }

    public static CompletableFuture<Boolean> any(Collection<? extends CompletableFuture<Boolean>> futures) {
        final CompletableFuture<Boolean> result = new CompletableFuture<>();
        final AtomicInteger remainingFutures = new AtomicInteger(futures.size());

        for (CompletableFuture<Boolean> future : futures) {
            future.whenComplete((futureResult, ex) -> {
                int newRemaining = remainingFutures.decrementAndGet();
                if (futureResult != null && futureResult) {
                    result.complete(true);
                    return;
                }
                if (newRemaining == 0) {
                    // we are at the last future, and none of the futures evaluated to true.
                    // so then we must have 'false' as the result.
                    future.complete(false);
                }
            });
        }

        return result;
    }
}
