package net.minecraft.server.network;

import io.netty.channel.Channel;
import io.netty.channel.EventLoopGroup;
import io.netty.channel.ServerChannel;
import io.netty.channel.local.LocalChannel;
import io.netty.channel.local.LocalServerChannel;
import io.netty.channel.socket.nio.NioServerSocketChannel;
import io.netty.channel.socket.nio.NioSocketChannel;
import org.jspecify.annotations.Nullable;

public abstract class EventLoopGroupHolder {
   private static final EventLoopGroupHolder NIO = new EventLoopGroupHolder("NIO", NioSocketChannel.class, NioServerSocketChannel.class) {};
   private static final EventLoopGroupHolder LOCAL = new EventLoopGroupHolder("Local", LocalChannel.class, LocalServerChannel.class) {};
   private final String type;
   private final Class<? extends Channel> channelCls;
   private final Class<? extends ServerChannel> serverChannelCls;
   private volatile @Nullable EventLoopGroup group;

   public static EventLoopGroupHolder remote(final boolean allowNativeTransport) {
      return NIO;
   }

   public static EventLoopGroupHolder local() {
      return LOCAL;
   }

   private EventLoopGroupHolder(final String type, final Class<? extends Channel> channelCls, final Class<? extends ServerChannel> serverChannelCls) {
      this.type = type;
      this.channelCls = channelCls;
      this.serverChannelCls = serverChannelCls;
   }

   public EventLoopGroup eventLoopGroup() {
      return this.group;
   }

   public Class<? extends Channel> channelCls() {
      return this.channelCls;
   }

   public Class<? extends ServerChannel> serverChannelCls() {
      return this.serverChannelCls;
   }
}
