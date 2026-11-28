package io.netty.channel;

public interface IoHandlerContext {
    boolean canBlock();
    boolean shouldReportActiveIoTime();
    long delayNanos(long nanos);
    void reportActiveIoTime(long nanos);
}
