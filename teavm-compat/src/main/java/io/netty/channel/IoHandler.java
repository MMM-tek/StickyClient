package io.netty.channel;

public interface IoHandler {
    default void wakeup() {}
    default void initialize() {}
    default void prepareToDestroy() {}
    default void destroy() {}
    default boolean isCompatible(Class<?> cls) { return true; }
    default IoRegistration register(IoHandle handle) { return null; }
    default int run(IoHandlerContext context) { return 0; }
}
