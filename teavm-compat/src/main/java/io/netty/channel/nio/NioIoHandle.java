package io.netty.channel.nio;

import io.netty.channel.IoHandle;

public interface NioIoHandle extends IoHandle {
    default void close() {}
    default void unregistered() {}
}
