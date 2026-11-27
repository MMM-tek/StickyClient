package io.netty.channel;

public interface IoHandler {
    default void wakeup() {}
    default void initialize() {}
    default void prepareToDestroy() {}
    default void destroy() {}
    default boolean isCompatible(Class<?> cls) { return true; }
    default Object register(Object handle) { return null; }
}
