package io.netty.channel;

public interface IoRegistration {
    default boolean cancel() { return true; }
    default boolean isValid() { return true; }
    default Object attachment() { return null; }
    default long submit(Object ops) { return 0L; }
}
