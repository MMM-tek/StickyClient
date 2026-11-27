package io.netty.channel;

import io.netty.util.concurrent.ThreadAwareExecutor;

public interface IoHandlerFactory {
    default boolean isChangingThreadSupported() { return false; }
    default IoHandler newHandler(ThreadAwareExecutor executor) { return null; }
}
