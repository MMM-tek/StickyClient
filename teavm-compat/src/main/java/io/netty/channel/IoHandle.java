package io.netty.channel;

public interface IoHandle {
    default void registered() {}
    default void unregistered() {}
    default void close() {}
}
