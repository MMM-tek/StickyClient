package io.netty.channel;

public interface IoHandlerFactory {
    default boolean isChangingThreadSupported() {
        return false;
    }

    default IoHandler newHandler(Object executor) {
        return null;
    }
}
