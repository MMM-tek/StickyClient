package io.netty.channel.local;

import io.netty.channel.IoHandle;

public interface LocalIoHandle extends IoHandle {
    default void registered() {}
    default void closeNow() {}
}
