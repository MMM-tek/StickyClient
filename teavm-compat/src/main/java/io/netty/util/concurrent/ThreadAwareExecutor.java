package io.netty.util.concurrent;

public interface ThreadAwareExecutor {
    default boolean isExecutorThread(Thread thread) { return false; }
    default void execute(Runnable command) {}
}
