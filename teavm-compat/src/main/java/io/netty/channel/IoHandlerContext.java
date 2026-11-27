package io.netty.channel;

public interface IoHandlerContext {
    default boolean canBlock() { return false; }
    default boolean shouldReportActiveIoTime() { return false; }
    default long delayNanos(long nanos) { return 0L; }
    default void reportActiveIoTime(long nanos) {}
}
