package io.netty.channel;

public interface IoRegistration {
    boolean cancel();
    boolean isValid();
    Object attachment();
    long submit(IoOps ops);
}
