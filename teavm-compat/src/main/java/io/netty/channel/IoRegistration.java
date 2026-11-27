package io.netty.channel;

public interface IoRegistration {
    default boolean cancel() { return true; }
}
