package org.example.family;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * Simple thread-safe ID generator. Not a full Singleton, but behaves as utility.
 */
public final class IdGenerator {
    private static final AtomicInteger SEQ = new AtomicInteger(0);

    private IdGenerator() {}

    public static String nextId() {
        int n = SEQ.incrementAndGet();
        return String.format("P%03d", n);
    }
}
