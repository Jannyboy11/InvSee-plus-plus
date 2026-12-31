package com.janboerman.invsee.utils;

import org.junit.jupiter.api.Test;

import java.util.concurrent.CompletableFuture;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CompletableFutureHelperTest {

    @Test
    public void testAny() {
        assertFalse(CompletableFutureHelper.any(Compat.listOf()).join());
        assertFalse(CompletableFutureHelper.any(Compat.listOf(CompletableFuture.completedFuture(false), CompletableFuture.completedFuture(false))).join());
        assertTrue(CompletableFutureHelper.any(Compat.listOf(CompletableFuture.completedFuture(false), CompletableFuture.completedFuture(true))).join());
    }
}
