package io.netty.channel.nio;

import io.netty.channel.IoHandle;
import io.netty.channel.IoRegistration;
import io.netty.channel.IoEvent;
import java.nio.channels.SelectableChannel;

public interface NioIoHandle extends IoHandle {
    default void close() {}
    default void unregistered() {}
    default SelectableChannel selectableChannel() { return null; }
    default void handle(IoRegistration reg, IoEvent event) {}
}
