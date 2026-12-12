package com.mycompany.myappserver;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import io.netty.bootstrap.ServerBootstrap;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.epoll.EpollIoHandler;
import io.netty.channel.epoll.EpollServerSocketChannel;
import io.netty.channel.EventLoopGroup;
import io.netty.channel.MultiThreadIoEventLoopGroup;

public class MyAppServer {

  static final Logger logger = LoggerFactory.getLogger(MyAppServer.class);

  public static void main(String[] args) {

    String appRoot = args[0];

    String inetAddr = args[1];
    int inetPort = Integer.parseInt(args[2]);

    EventLoopGroup eventLoopGroup = new MultiThreadIoEventLoopGroup(EpollIoHandler.newFactory());

    Runtime.getRuntime().addShutdownHook(new Thread() {

      @Override
      public void run() {

        if (!eventLoopGroup.isShuttingDown()) {

          logger.warn("Gracefully shutting down MyAppServer");
          eventLoopGroup.shutdownGracefully();

        }

      }

    });

    ChannelInitializer myChannelInitializer = new MyChannelInitializer(appRoot);

    ServerBootstrap serverBootstrap = new ServerBootstrap();
    serverBootstrap.group(eventLoopGroup).channel(EpollServerSocketChannel.class);
    serverBootstrap.childHandler(myChannelInitializer);

    try {

      logger.warn("Starting MyAppServer");
      serverBootstrap.bind(inetAddr, inetPort).sync().channel().closeFuture().sync();

    } catch (Exception e) {

      logger.error(e.getMessage(), e);

    }

    logger.warn("Gracefully shutting down MyAppServer");
    eventLoopGroup.shutdownGracefully();

  }

}

