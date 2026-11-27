package io.netty.channel;

public interface IoHandlerFactory {
    default boolean isChangingThreadSupported() {
        return false;
    }
}
